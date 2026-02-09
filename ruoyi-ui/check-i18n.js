const fs = require('fs');
const path = require('path');

// 页面目录
const viewsDir = path.join(__dirname, 'src/views');

// 存储结果
const results = {
  totalPages: 0,
  pagesWithHardcodedChinese: []
};

// 检测硬编码中文的正则
const chineseRegex = /[\u4e00-\u9fa5]+/;

// 忽略的文件模式
const ignorePatterns = [
  'script.js',
  'components'
];

// 递归读取目录
function readDir(dir) {
  const files = fs.readdirSync(dir);
  files.forEach(file => {
    // 忽略特定文件和目录
    if (ignorePatterns.some(pattern => file.includes(pattern))) {
      return;
    }
    
    const fullPath = path.join(dir, file);
    const stat = fs.statSync(fullPath);
    
    if (stat.isDirectory()) {
      readDir(fullPath);
    } else if (file.endsWith('.vue')) {
      checkVueFile(fullPath);
    }
  });
}

// 检查Vue文件
function checkVueFile(filePath) {
  const relativePath = path.relative(__dirname, filePath);
  results.totalPages++;
  
  try {
    const content = fs.readFileSync(filePath, 'utf8');
    
    // 查找所有包含中文的行
    const chineseLines = [];
    const lines = content.split('\n');
    
    for (let i = 0; i < lines.length; i++) {
      if (chineseRegex.test(lines[i])) {
        // 过滤掉注释和可能的国际化配置
        if (!lines[i].trim().startsWith('//') && 
            !lines[i].trim().startsWith('/*') && 
            !lines[i].includes('$t(') &&
            !lines[i].includes('zh:')) {
          chineseLines.push({
            line: i + 1,
            content: lines[i].trim().substring(0, 80) + '...'
          });
        }
      }
    }
    
    if (chineseLines.length > 0) {
      results.pagesWithHardcodedChinese.push({
        file: relativePath,
        lines: chineseLines.slice(0, 5) // 只保留前5个
      });
    }
  } catch (error) {
    console.error(`Error reading ${filePath}: ${error.message}`);
  }
}

// 开始检查
console.log('开始检查所有页面中的硬编码中文...');
readDir(viewsDir);

// 输出结果
console.log('=== 国际化检查结果 ===');
console.log(`总检查页面数: ${results.totalPages}`);
console.log(`包含硬编码中文的页面数: ${results.pagesWithHardcodedChinese.length}\n`);

if (results.pagesWithHardcodedChinese.length > 0) {
  console.log('需要国际化的页面:');
  results.pagesWithHardcodedChinese.forEach(page => {
    console.log(`\n  📄 ${page.file}`);
    page.lines.forEach(line => {
      console.log(`    第${line.line}行: ${line.content}`);
    });
    if (page.lines.length >= 5) {
      console.log('    ... 还有更多硬编码中文行');
    }
  });
  console.log('');
} else {
  console.log('✅ 很好！所有页面都已正确国际化。');
}

console.log('\n检查完成！');