module.exports = {
  devServer: {
    port: 8081,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    },
    client: {
      overlay: {
        errors: false,
        warnings: false
      }
    }
  },
  lintOnSave: false
}
