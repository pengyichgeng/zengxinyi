const iconFiles = require.context('@/subpackage/static', true, /^.*r_.*\.(png|jpg|jpeg|svg|webp|gif)$/)

export const icons = iconFiles.keys().reduce((icons, iconPath) => {
  const iconUrl = iconPath.replace(/^\.\//, '')
  let iconName = iconUrl.replace(/\.(png|jpg|jpeg|svg|webp|gif)$/, '')
  iconName = iconName.replace('/', '_')
  const icon = iconFiles(iconPath)
  icons[iconName] = icon
  return icons
}, {})

export default icons