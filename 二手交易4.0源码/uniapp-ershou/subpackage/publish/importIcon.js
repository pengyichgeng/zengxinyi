const iconFiles = require.context('@/subpackage/static', false, /^.*p_.*\.(png|jpg|jpeg|svg|webp|gif)$/)

const icons = iconFiles.keys().reduce((icons, iconPath) => {
  const iconUrl = iconPath.replace(/^\.\//, '')
  const iconName = iconUrl.replace(/\.(png|jpg|jpeg|svg|webp|gif)$/, '')
  const icon = iconFiles(iconPath)
  icons[iconName] = icon
  return icons
}, {})

export default icons