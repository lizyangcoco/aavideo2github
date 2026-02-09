<template>
  <footer class="bg-secondary border-t border-gray-800 py-6">
    <div class="container mx-auto px-4">
      <div class="flex flex-col md:flex-row justify-between items-center">
        <div class="mb-4 md:mb-0">
          <p class="text-gray-400 text-sm">© 2024 AI视频接口平台. 保留所有权利</p>
        </div>
        <div class="flex space-x-6">
          <a href="#" class="text-gray-400 hover:text-white transition-colors">
            <i class="fa fa-github text-lg"></i>
          </a>
          <a href="#" class="text-gray-400 hover:text-white transition-colors">
            <i class="fa fa-file-text text-lg"></i>
          </a>
          <a href="#" class="text-gray-400 hover:text-white transition-colors">
            <i class="fa fa-support text-lg"></i>
          </a>
        </div>
      </div>
    </div>
  </footer>
</template>

<script>
export default {
  name: 'Footer'
}
</script>

<style lang="scss" scoped>
footer {
  background-color: #0F172A;
  border-top: 1px solid #333333;
  padding: 1.5rem 0;
  box-shadow: 0 -1px 3px 0 rgba(0, 0, 0, 0.3);

  .container {
    width: 100%;
    max-width: 1200px;
    margin: 0 auto;
    padding: 0 1rem;
  }

  .flex {
    display: flex;
  }

  .flex-col {
    flex-direction: column;
  }

  @media (min-width: 768px) {
    .md\:flex-row {
      flex-direction: row;
    }

    .md\:mb-0 {
      margin-bottom: 0;
    }

    .md\:justify-between {
      justify-content: space-between;
    }
  }

  .justify-between {
    justify-content: space-between;
  }

  .items-center {
    align-items: center;
  }

  .mb-4 {
    margin-bottom: 1rem;
  }

  .text-gray-400 {
    color: #94a3b8;
  }

  .text-sm {
    font-size: 0.875rem;
    line-height: 1.25rem;
  }

  .space-x-6 {
    gap: 1.5rem;
  }

  a {
    text-decoration: none;
    color: #94a3b8;
    transition: color 0.3s ease;
  }

  a:hover {
    color: #ffffff;
  }

  .text-lg {
    font-size: 1.125rem;
    line-height: 1.75rem;
  }

  .transition-colors {
    transition-property: color, background-color, border-color, text-decoration-color, fill, stroke;
    transition-timing-function: cubic-bezier(0.4, 0, 0.2, 1);
    transition-duration: 0.3s;
  }
}
</style>
