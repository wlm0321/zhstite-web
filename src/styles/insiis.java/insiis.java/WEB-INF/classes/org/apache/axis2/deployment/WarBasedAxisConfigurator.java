/*     */ package WEBorg.apache.axis2.deployment;
/*     */ 
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URL;
/*     */ import java.util.HashMap;
/*     */ import javax.servlet.ServletConfig;
/*     */ import javax.xml.stream.XMLStreamException;
/*     */ import org.apache.axis2.AxisFault;
/*     */ import org.apache.axis2.context.ConfigurationContext;
/*     */ import org.apache.axis2.deployment.DeploymentEngine;
/*     */ import org.apache.axis2.deployment.DeploymentException;
/*     */ import org.apache.axis2.deployment.repository.util.ArchiveReader;
/*     */ import org.apache.axis2.description.AxisServiceGroup;
/*     */ import org.apache.axis2.description.Parameter;
/*     */ import org.apache.axis2.engine.AxisConfiguration;
/*     */ import org.apache.axis2.engine.AxisConfigurator;
/*     */ import org.apache.axis2.transport.http.HTTPConstants;
/*     */ import org.apache.axis2.util.Loader;
/*     */ import org.apache.commons.logging.Log;
/*     */ import org.apache.commons.logging.LogFactory;
/*     */ 
/*     */ 
/*     */ public class WarBasedAxisConfigurator
/*     */   extends DeploymentEngine
/*     */   implements AxisConfigurator
/*     */ {
/*  32 */   private static final Log log = LogFactory.getLog(org.apache.axis2.deployment.WarBasedAxisConfigurator.class);
/*     */ 
/*     */   
/*     */   private ServletConfig config;
/*     */ 
/*     */   
/*     */   public static final String PARAM_AXIS2_XML_PATH = "axis2.xml.path";
/*     */   
/*     */   public static final String PARAM_AXIS2_XML_URL = "axis2.xml.url";
/*     */   
/*     */   public static final String PARAM_AXIS2_REPOSITORY_PATH = "axis2.repository.path";
/*     */   
/*     */   public static final String PARAM_AXIS2_REPOSITORY_URL = "axis2.repository.url";
/*     */ 
/*     */   
/*     */   public WarBasedAxisConfigurator(ServletConfig servletConfig) throws DeploymentException {
/*     */     try {
/*  49 */       this.config = servletConfig;
/*  50 */       InputStream axis2Stream = null;
/*     */ 
/*     */       
/*     */       try {
/*  54 */         String webpath = this.config.getServletContext().getRealPath("");
/*  55 */         if (webpath == null || webpath.length() == 0) {
/*  56 */           webpath = this.config.getServletContext().getRealPath("/");
/*     */         }
/*  58 */         if (webpath != null && !"".equals(webpath)) {
/*  59 */           log.debug("setting web location string: " + webpath);
/*  60 */           File weblocation = new File(webpath);
/*  61 */           setWebLocationString(weblocation.getAbsolutePath());
/*     */         } 
/*     */         
/*  64 */         String axis2xmlpath = this.config.getInitParameter("axis2.xml.path");
/*  65 */         if (axis2xmlpath != null) {
/*     */           
/*  67 */           axis2Stream = new FileInputStream(axis2xmlpath);
/*  68 */           log.debug("using axis2.xml from path: " + axis2xmlpath);
/*     */         } 
/*     */         
/*  71 */         if (axis2Stream == null) {
/*  72 */           String axisurl = this.config.getInitParameter("axis2.xml.url");
/*  73 */           if (axisurl != null) {
/*  74 */             axis2Stream = (new URL(axisurl)).openStream();
/*  75 */             log.debug("loading axis2.xml from URL: " + axisurl);
/*     */           } 
/*     */         } 
/*     */         
/*  79 */         if (axis2Stream == null) {
/*     */           
/*  81 */           axis2Stream = this.config.getServletContext().getResourceAsStream("/WEB-INF/conf/axis2.xml");
/*     */           
/*  83 */           log.debug("trying to load axis2.xml from module: /WEB-INF/conf/axis2.xml");
/*     */         } 
/*     */         
/*  86 */         if (axis2Stream == null)
/*     */         {
/*  88 */           axis2Stream = this.config.getServletContext().getResourceAsStream("/WEB-INF/axis2.xml");
/*     */           
/*  90 */           log.debug("trying to load axis2.xml from module: /WEB-INF/axis2.xml");
/*     */         }
/*     */       
/*  93 */       } catch (Exception e) {
/*  94 */         log.error(e, e);
/*  95 */         log.warn("Using default configuration: org/apache/axis2/deployment/axis2_default.xml");
/*     */       } 
/*     */       
/*  98 */       if (axis2Stream == null) {
/*  99 */         log.info("Could not find axis2.xml, loading default org/apache/axis2/deployment/axis2_default.xml from classpath");
/*     */         
/* 101 */         axis2Stream = Loader.getResourceAsStream("org/apache/axis2/deployment/axis2_default.xml");
/*     */       } 
/*     */       
/* 104 */       this.axisConfig = populateAxisConfiguration(axis2Stream);
/*     */       
/* 106 */       if (axis2Stream != null) {
/* 107 */         axis2Stream.close();
/*     */       }
/* 109 */       Parameter param = new Parameter();
/* 110 */       param.setName("artifactsDIR");
/* 111 */       File f = new File((File)this.config.getServletContext().getAttribute("javax.servlet.context.tempdir"), "_axis2");
/* 112 */       if (f.exists() || f.mkdirs()) {
/* 113 */         param.setValue(f);
/*     */       } else {
/* 115 */         f = new File(System.getProperty("java.io.tmpdir"), "_axis2");
/* 116 */         if (f.exists() || f.mkdirs()) {
/* 117 */           param.setValue(f);
/*     */         } else {
/* 119 */           throw new DeploymentException("Unable to create a temporary working directory");
/*     */         } 
/*     */       } 
/*     */       try {
/* 123 */         this.axisConfig.addParameter(param);
/* 124 */       } catch (AxisFault axisFault) {
/* 125 */         log.error(axisFault.getMessage(), (Throwable)axisFault);
/*     */       } 
/* 127 */     } catch (DeploymentException e) {
/* 128 */       log.error(e.getMessage(), (Throwable)e);
/* 129 */       throw e;
/* 130 */     } catch (IOException e) {
/* 131 */       log.error(e.getMessage(), e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AxisConfiguration getAxisConfiguration() throws AxisFault {
/*     */     try {
/* 140 */       String repository = this.config.getInitParameter("axis2.repository.path");
/* 141 */       if (repository != null) {
/* 142 */         loadRepository(repository);
/* 143 */         log.debug("loaded repository from path: " + repository);
/*     */       } 
/*     */       
/* 146 */       if (repository == null) {
/* 147 */         repository = this.config.getInitParameter("axis2.repository.url");
/* 148 */         if (repository != null) {
/* 149 */           loadRepositoryFromURL(new URL(repository));
/* 150 */           log.debug("loaded repository from url: " + repository);
/*     */         } 
/*     */       } 
/*     */       
/* 154 */       if (repository == null) {
/* 155 */         if (this.config.getServletContext().getRealPath("") != null)
/*     */         {
/* 157 */           repository = this.config.getServletContext().getRealPath("/WEB-INF");
/*     */         }
/* 159 */         if (repository == null && 
/* 160 */           this.config.getServletContext().getRealPath("/") != null)
/*     */         {
/* 162 */           repository = this.config.getServletContext().getRealPath("/WEB-INF");
/*     */         }
/*     */         
/* 165 */         System.out.println("杩涘叆鑷紪鏂规硶鍓嶄竴姝ワ紒锛?);
/* 166 */         if (repository == null && this.config.getServletContext().getRealPath("/WEB-INF") == null) {
/* 167 */           System.out.println("杩涘叆鑷紪鏂规硶锛侊紒");
/*     */           try {
/* 169 */             URL u = this.config.getServletContext().getResource("/WEB-INF");
/* 170 */             repository = u.getPath();
/* 171 */           } catch (MalformedURLException e) {
/* 172 */             e.printStackTrace();
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 180 */         if (repository != null) {
/* 181 */           loadRepository(repository);
/* 182 */           log.debug("loaded repository from /WEB-INF folder (unpacked war)");
/*     */         } 
/*     */       } 
/*     */       
/* 186 */       if (repository == null) {
/* 187 */         URL url = this.config.getServletContext().getResource("/WEB-INF/");
/* 188 */         if (url != null) {
/* 189 */           repository = url.toString();
/* 190 */           loadRepositoryFromURL(url);
/* 191 */           log.debug("loaded repository from /WEB-INF/ folder (URL)");
/*     */         } 
/*     */       } 
/*     */       
/* 195 */       if (repository == null) {
/* 196 */         loadFromClassPath();
/* 197 */         log.debug("loaded repository from classpath");
/*     */       }
/*     */     
/* 200 */     } catch (Exception ex) {
/* 201 */       log.error(ex + ": loading repository from classpath", ex);
/* 202 */       loadFromClassPath();
/*     */     } 
/* 204 */     this.axisConfig.setConfigurator(this);
/* 205 */     return this.axisConfig;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadServices() {
/*     */     try {
/* 212 */       String repository = this.config.getInitParameter("axis2.repository.path");
/* 213 */       if (repository != null) {
/* 214 */         super.loadServices();
/* 215 */         log.debug("loaded services from path: " + repository);
/*     */         
/*     */         return;
/*     */       } 
/* 219 */       repository = this.config.getInitParameter("axis2.repository.url");
/* 220 */       if (repository != null) {
/* 221 */         loadServicesFromUrl(new URL(repository));
/* 222 */         log.debug("loaded services from URL: " + repository);
/*     */         return;
/*     */       } 
/* 225 */       loadServicesFromWebInf();
/* 226 */       if (this.config.getServletContext().getRealPath("") != null || this.config.getServletContext().getRealPath("/") != null || this.config.getServletContext().getResource("/") != null) {
/*     */         
/* 228 */         super.loadServices();
/* 229 */         log.debug("loaded services from webapp");
/*     */         
/*     */         return;
/*     */       } 
/* 233 */       URL url = this.config.getServletContext().getResource("/WEB-INF/");
/* 234 */       if (url != null) {
/* 235 */         loadServicesFromUrl(url);
/* 236 */         log.debug("loaded services from /WEB-INF/ folder (URL)");
/*     */       } 
/* 238 */     } catch (MalformedURLException e) {
/* 239 */       log.info(e.getMessage());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void engageGlobalModules() throws AxisFault {
/* 245 */     engageModules();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void loadServicesFromWebInf() {
/*     */     try {
/* 252 */       InputStream servicexml = this.config.getServletContext().getResourceAsStream("/WEB-INF/services.xml");
/*     */       
/* 254 */       if (servicexml != null) {
/* 255 */         HashMap<Object, Object> wsdlServices = new HashMap<Object, Object>();
/* 256 */         ArchiveReader archiveReader = new ArchiveReader();
/* 257 */         String path = this.config.getServletContext().getRealPath("/WEB-INF");
/* 258 */         if (path != null) {
/* 259 */           archiveReader.processFilesInFolder(new File(path), wsdlServices);
/*     */         }
/* 261 */         AxisServiceGroup serviceGroup = DeploymentEngine.buildServiceGroup(servicexml, Thread.currentThread().getContextClassLoader(), "annonServiceGroup", this.configContext, archiveReader, wsdlServices);
/*     */         
/* 263 */         this.axisConfig.addServiceGroup(serviceGroup);
/*     */       } 
/* 265 */     } catch (AxisFault axisFault) {
/* 266 */       log.info(axisFault);
/* 267 */     } catch (FileNotFoundException e) {
/* 268 */       log.info(e);
/* 269 */     } catch (XMLStreamException e) {
/* 270 */       log.info(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setConfigContext(ConfigurationContext configContext) {
/* 276 */     configContext.setProperty(HTTPConstants.MC_HTTP_SERVLETCONTEXT, this.config.getServletContext());
/*     */     
/* 278 */     Parameter servletConfigParam = new Parameter();
/* 279 */     servletConfigParam.setName(HTTPConstants.HTTP_SERVLETCONFIG);
/* 280 */     servletConfigParam.setValue(this.config);
/*     */     try {
/* 282 */       configContext.getAxisConfiguration().addParameter(servletConfigParam);
/* 283 */     } catch (AxisFault axisFault) {
/* 284 */       log.error(axisFault.getMessage(), (Throwable)axisFault);
/*     */     } 
/* 286 */     super.setConfigContext(configContext);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\org\apache\axis2\deployment\WarBasedAxisConfigurator.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
