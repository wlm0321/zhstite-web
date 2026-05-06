/*     */ package WEB.com.lbs.cp.webcontroller;
/*     */ 
/*     */ import com.lbs.commons.GlobalNames;
/*     */ import com.lbs.cp.security.SecurityUtil;
/*     */ import com.lbs.cp.sysmanager.entity.SysGroup;
/*     */ import com.lbs.cp.sysmanager.entity.SysUser;
/*     */ import com.lbs.cp.sysmanager.entity.Sysdatapopedom;
/*     */ import com.lbs.cp.sysmanager.function.bp.FunctionDTO;
/*     */ import com.lbs.cp.sysmanager.user.bp.UserBSImp;
/*     */ import com.lbs.cp.taglib.WizardURL;
/*     */ import com.lbs.cp.tree.Trees;
/*     */ import com.lbs.cp.util.MenuHelper;
/*     */ import com.lbs.cp.util.SysManagerUtil;
/*     */ import com.lbs.leaf.CurrentUser;
/*     */ import com.lbs.leaf.IPersistence;
/*     */ import com.lbs.leaf.Platform;
/*     */ import com.lbs.leaf.exception.BusinessException;
/*     */ import com.lbs.leaf.util.LeafHttpUtil;
/*     */ import com.lbs.leaf.verifycode.internal.VerfyCodeUtil;
/*     */ import com.lbs.leaf.webcontroller.AbstractSafetyFilter;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import javax.servlet.FilterChain;
/*     */ import javax.servlet.RequestDispatcher;
/*     */ import javax.servlet.ServletException;
/*     */ import javax.servlet.ServletRequest;
/*     */ import javax.servlet.ServletResponse;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import javax.servlet.http.HttpSession;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Sicp3SafetyFilter
/*     */   extends AbstractSafetyFilter
/*     */ {
/*     */   public void doFilter(ServletRequest paramServletRequest, ServletResponse paramServletResponse, FilterChain paramFilterChain) throws IOException, ServletException {
/*  43 */     ServletRequest localServletRequest = paramServletRequest;
/*  44 */     ServletResponse localServletResponse = paramServletResponse;
/*  45 */     FilterChain localFilterChain = paramFilterChain;
/*  46 */     HttpServletRequest localHttpServletRequest = (HttpServletRequest)paramServletRequest;
/*  47 */     HttpServletResponse localHttpServletResponse = (HttpServletResponse)paramServletResponse;
/*  48 */     String str1 = localHttpServletRequest.getContextPath();
/*  49 */     String str2 = localHttpServletRequest.getServletPath();
/*  50 */     String str3 = LeafHttpUtil.getRequestResource(localHttpServletRequest);
/*  51 */     String str4 = LeafHttpUtil.calcReqFunction(localHttpServletRequest);
/*  52 */     AbstractSafetyFilter.logger.info("\n\tProcess request : " + str1 + str3);
/*     */     
/*  54 */     if (isUrlShouldIgnore(str2) || isFreeRequests(str4)) {
/*     */       
/*  56 */       paramFilterChain.doFilter(paramServletRequest, paramServletResponse);
/*     */       return;
/*     */     } 
/*  59 */     if (GlobalNames.LOGON_ACTION.equals(str2)) {
/*     */       
/*  61 */       if (a(localHttpServletRequest)) {
/*     */         
/*  63 */         this.servCtx.getRequestDispatcher(GlobalNames.INDEX_PAGE).forward((ServletRequest)localHttpServletRequest, (ServletResponse)localHttpServletResponse);
/*     */       }
/*     */       else {
/*     */         
/*  67 */         localHttpServletResponse.sendRedirect(localHttpServletResponse.encodeRedirectURL(String.valueOf(str1) + GlobalNames.LOGON_DIALOG_PAGE));
/*     */       } 
/*     */       return;
/*     */     } 
/*  71 */     HttpSession localObject1 = localHttpServletRequest.getSession(false);
/*  72 */     if (localObject1 == null) {
/*     */       
/*  74 */       AbstractSafetyFilter.sysLog.error("Session瓒呮椂锛屽彇鍒扮殑Session涓簄ull锛?);
/*  75 */       doError(localHttpServletRequest, "娌℃湁鐧诲綍鎴栬秴鏃讹紝璇烽噸鏂扮櫥褰曪紒");
/*  76 */       localHttpServletResponse.sendRedirect(localHttpServletResponse.encodeRedirectURL(String.valueOf(str1) + GlobalNames.RELOGON_PAGE));
/*     */       return;
/*     */     } 
/*  79 */     List localList = (List)localObject1.getAttribute(GlobalNames.FUNCTION_LIST);
/*  80 */     if (localList == null) {
/*     */       
/*  82 */       AbstractSafetyFilter.sysLog.error("Session瓒呮椂锛屽彇鍒扮殑FUNCTION_LIST涓簄ull锛?);
/*  83 */       doError(localHttpServletRequest, "娌℃湁鐧诲綍鎴栬秴鏃讹紝璇烽噸鏂扮櫥褰曪紒");
/*  84 */       localHttpServletResponse.sendRedirect(localHttpServletResponse.encodeRedirectURL(String.valueOf(str1) + GlobalNames.RELOGON_PAGE));
/*     */       return;
/*     */     } 
/*  87 */     if (GlobalNames.LOGOFF_ACTION.equals(str2)) {
/*     */       
/*  89 */       AbstractSafetyFilter.sysLog.doLogoffLog((CurrentUser)localObject1.getAttribute(GlobalNames.CURRENT_USER));
/*  90 */       if (localObject1 != null)
/*  91 */         localObject1.invalidate(); 
/*  92 */       localHttpServletResponse.sendRedirect(localHttpServletResponse.encodeRedirectURL(String.valueOf(str1) + GlobalNames.RELOGON_PAGE));
/*     */       return;
/*     */     } 
/*  95 */     if (GlobalNames.RELOGON_ACTION.equals(str2)) {
/*     */       
/*  97 */       AbstractSafetyFilter.sysLog.doLogoffLog((CurrentUser)localObject1.getAttribute(GlobalNames.CURRENT_USER));
/*  98 */       if (localObject1 != null)
/*  99 */         localObject1.invalidate(); 
/* 100 */       localHttpServletResponse.sendRedirect(localHttpServletResponse.encodeRedirectURL(String.valueOf(str1) + GlobalNames.RELOGON_PAGE));
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 105 */     if (GlobalNames.CLEAN_SESSION_ACTION.equals(str2)) {
/*     */       
/* 107 */       if (localObject1 != null) {
/*     */         
/* 109 */         String str5 = paramServletRequest.getParameter("name");
/* 110 */         if (str5 != null) {
/*     */           
/* 112 */           String[] names = str5.split(",");
/* 113 */           for (int i = 0; i < names.length; i++)
/* 114 */             localObject1.removeAttribute(names[i]); 
/*     */         } 
/*     */       } 
/*     */       return;
/*     */     } 
/* 119 */     if (GlobalNames.MENU_ACTION.equals(str2)) {
/*     */       
/* 121 */       String str5 = localHttpServletRequest.getParameter(GlobalNames.MENU_NAME);
/*     */       
/*     */       try {
/* 124 */         Object localObject2 = localHttpServletRequest.getSession().getAttribute(GlobalNames.MENU_TREE);
/* 125 */         localHttpServletRequest.getSession().setAttribute(GlobalNames.MENU_XML, MenuHelper.getSubTree((Trees)localObject2, str5));
/*     */       }
/* 127 */       catch (Exception localException) {
/*     */         
/* 129 */         AbstractSafetyFilter.logger.error(localException, localException);
/* 130 */         doError(localHttpServletRequest, "鍒涘缓鑿滃崟鍑洪敊锛?);
/* 131 */         AbstractSafetyFilter.sysLog.info("======##=====鍒涘缓鑿滃崟澶辫触锛? + localException.toString());
/*     */       } 
/* 133 */       RequestDispatcher localRequestDispatcher = this.servCtx.getRequestDispatcher(GlobalNames.MENU_PAGE);
/* 134 */       localRequestDispatcher.forward((ServletRequest)localHttpServletRequest, (ServletResponse)localHttpServletResponse);
/*     */       return;
/*     */     } 
/* 137 */     if (!a(localHttpServletRequest, localList, str4)) {
/*     */       
/* 139 */       localHttpServletResponse.sendRedirect(localHttpServletResponse.encodeRedirectURL(String.valueOf(str1) + GlobalNames.MAIN_PAGE));
/*     */       return;
/*     */     } 
/* 142 */     paramFilterChain.doFilter(paramServletRequest, paramServletResponse);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean a(HttpServletRequest paramHttpServletRequest) {
/* 147 */     if (!this.logonVerfycodeRequired)
/* 148 */       AbstractSafetyFilter.sysLog.warn("鐧诲綍鍥惧舰鐮佹牎楠屽姛鑳藉凡琚叧闂紝鏍￠獙鐮佷俊鎭皢琚拷鐣ャ€傝嫢瑕佹墦寮€鐧诲綍鍥惧舰鐮佹牎楠屽姛鑳斤紝璇蜂慨鏀箇eb.xml鏂囦欢銆?); 
/* 149 */     if (this.logonVerfycodeRequired && !VerfyCodeUtil.isVerfyCodeValid(paramHttpServletRequest, true)) {
/*     */       
/* 151 */       doError(paramHttpServletRequest, "楠岃瘉鐮侀敊璇紒");
/* 152 */       return false;
/*     */     } 
/* 154 */     String str1 = paramHttpServletRequest.getParameter(GlobalNames.USERNAME);
/* 155 */     String str2 = paramHttpServletRequest.getParameter(GlobalNames.PASSWD);
/* 156 */     String str3 = "";
/* 157 */     UserBSImp localUserBSImp = new UserBSImp();
/* 158 */     SysUser localSysUser = null;
/* 159 */     List localList1 = null;
/* 160 */     List localList2 = null;
/* 161 */     List localList3 = null;
/* 162 */     SysGroup localSysGroup = null;
/* 163 */     HttpSession localHttpSession = paramHttpServletRequest.getSession(true);
/*     */     
/*     */     try {
/* 166 */       localSysUser = localUserBSImp.findByUsername(str1);
/* 167 */       if (localSysUser == null) {
/*     */         
/* 169 */         doError(paramHttpServletRequest, "鐢ㄦ埛鍚嶆垨瀵嗙爜涓嶅锛?);
/* 170 */         return false;
/*     */       } 
/* 172 */       str3 = localSysUser.getUserid();
/* 173 */       if (localSysUser == null && SysManagerUtil.isAdmin(str3)) {
/*     */         
/* 175 */         localSysUser = new SysUser();
/* 176 */         localSysUser.setUsername(GlobalNames.SUPER_USERS[0]);
/* 177 */         localSysUser.setPasswd(SecurityUtil.doMD5(GlobalNames.SUPER_USERS[0]));
/* 178 */         doError(paramHttpServletRequest, "绯荤粺涓病鏈夌敤鎴锋暟鎹垨娌℃湁瓒呯骇鐢ㄦ埛鐨勬暟鎹紝璇锋鏌ワ紒");
/*     */       } 
/* 180 */       if (localSysUser == null) {
/*     */         
/* 182 */         doError(paramHttpServletRequest, "鐢ㄦ埛鍚嶆垨瀵嗙爜涓嶅锛?);
/* 183 */         return false;
/*     */       } 
/* 185 */       str2 = (str2 == null) ? "" : str2.trim();
/* 186 */       if (!str2.equals(localSysUser.getPasswd())) {
/*     */         
/* 188 */         doError(paramHttpServletRequest, "鐢ㄦ埛鍚嶆垨瀵嗙爜涓嶅锛?);
/* 189 */         return false;
/*     */       } 
/* 191 */       localList1 = localUserBSImp.findFunctionListByUserid(str3);
/* 192 */       if (localList1 == null) {
/*     */         
/* 194 */         doError(paramHttpServletRequest, "娌℃湁璁块棶鏉冮檺鍒楄〃锛?);
/* 195 */         return false;
/*     */       } 
/* 197 */       if (SysManagerUtil.isAdmin(localSysUser.getUsername())) {
/* 198 */         localList2 = localUserBSImp.findAllDPPDRoles();
/*     */       } else {
/* 200 */         localList2 = localUserBSImp.findDPPDRoleListByUserid(str3);
/* 201 */       }  localList3 = a(str3);
/*     */     }
/* 203 */     catch (BusinessException localBusinessException) {
/*     */       
/* 205 */       AbstractSafetyFilter.logger.error(localBusinessException, (Throwable)localBusinessException);
/* 206 */       doError(paramHttpServletRequest, localBusinessException.getMessage());
/* 207 */       return false;
/*     */     } 
/* 209 */     CurrentUser localCurrentUser = new CurrentUser();
/* 210 */     String str4 = localUserBSImp.findRegionname(localSysUser.getRegionid());
/* 211 */     localCurrentUser.setUser(localSysUser);
/* 212 */     localCurrentUser.setGroup(localSysGroup);
/* 213 */     localCurrentUser.setRegionid(localSysUser.getRegionid());
/* 214 */     localCurrentUser.setRegionname(str4);
/* 215 */     localCurrentUser.setIp(paramHttpServletRequest.getRemoteAddr());
/* 216 */     localCurrentUser.setDPRoles(localList2);
/* 217 */     localCurrentUser.setDPRolesRight(localList3);
/* 218 */     localHttpSession.setAttribute(GlobalNames.CURRENT_USER, localCurrentUser);
/* 219 */     localHttpSession.setAttribute(GlobalNames.FUNCTION_LIST, localList1);
/* 220 */     if (!afterLogonProcess(paramHttpServletRequest))
/* 221 */       return false; 
/* 222 */     AbstractSafetyFilter.sysLog.doLogonLog(localCurrentUser);
/*     */     
/*     */     try {
/* 225 */       MenuHelper.makeCommonTree(paramHttpServletRequest, localList1);
/*     */     }
/* 227 */     catch (Exception localException) {
/*     */       
/* 229 */       AbstractSafetyFilter.logger.error(localException, localException);
/* 230 */       doError(paramHttpServletRequest, "鍒涘缓鑿滃崟鍑洪敊锛?);
/* 231 */       AbstractSafetyFilter.sysLog.info("=======##====鍒涘缓鑿滃崟澶辫触锛? + localException.toString());
/*     */     } 
/* 233 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private List a(String paramString) {
/* 238 */     ArrayList localArrayList1 = new ArrayList();
/* 239 */     List localList1 = null;
/* 240 */     ArrayList<?> localArrayList2 = new ArrayList();
/* 241 */     List<?> localList2 = null;
/* 242 */     if (!SysManagerUtil.isAdmin(paramString.trim())) {
/*     */       
/* 244 */       UserBSImp localUserBSImp = new UserBSImp();
/* 245 */       localList1 = localUserBSImp.findUPPDRolesByUserid(paramString);
/* 246 */       if (localList1 != null)
/* 247 */         localArrayList1.addAll(localList1); 
/* 248 */       Iterator<Sysdatapopedom> localIterator = localArrayList1.iterator();
/* 249 */       while (localIterator.hasNext()) {
/*     */         
/* 251 */         Sysdatapopedom localSysdatapopedom = localIterator.next();
/* 252 */         localList2 = jdMethod_if(localSysdatapopedom.getPopedomid());
/* 253 */         if (localList2 != null) {
/*     */           
/* 255 */           localArrayList2.removeAll(localList2);
/* 256 */           localArrayList2.addAll(localList2);
/*     */         } 
/*     */       } 
/*     */     } 
/* 260 */     return localArrayList2;
/*     */   }
/*     */ 
/*     */   
/*     */   private List jdMethod_if(String paramString) {
/* 265 */     StringBuffer localStringBuffer = new StringBuffer(128);
/* 266 */     List localList = null;
/* 267 */     IPersistence localIPersistence = Platform.getPersistence();
/* 268 */     localStringBuffer.append(" from Sysdppdommap t where t.popedomid = '");
/* 269 */     localStringBuffer.append(paramString);
/* 270 */     localStringBuffer.append("'");
/* 271 */     localList = localIPersistence.query(localStringBuffer.toString(), -1);
/* 272 */     return localList;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean afterLogonProcess(HttpServletRequest paramHttpServletRequest) {
/* 277 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean a(HttpServletRequest paramHttpServletRequest, List paramList, String paramString) {
/* 282 */     String str1 = paramHttpServletRequest.getParameter(GlobalNames.METHOD);
/* 283 */     if (str1 != null && ("commonQuery".equals(str1) || "goBack".equals(str1)))
/* 284 */       return true; 
/* 285 */     AbstractSafetyFilter.sysLog.info("========##=====request function : " + paramString);
/* 286 */     if (isFreeRequests(paramString))
/* 287 */       return true; 
/* 288 */     boolean bool = false;
/* 289 */     Iterator<FunctionDTO> localIterator = paramList.iterator();
/* 290 */     while (localIterator.hasNext()) {
/*     */       
/* 292 */       FunctionDTO localFunctionDTO = localIterator.next();
/* 293 */       if (paramString.equals(localFunctionDTO.getLocation())) {
/*     */         
/* 295 */         bool = true;
/* 296 */         CurrentUser localCurrentUser = (CurrentUser)paramHttpServletRequest.getSession().getAttribute(GlobalNames.CURRENT_USER);
/* 297 */         localCurrentUser.setCurFunction(localFunctionDTO);
/* 298 */         doWizard(paramHttpServletRequest);
/* 299 */         if (GlobalNames.MENU_LEAF.equals(localFunctionDTO.getType())) {
/* 300 */           paramHttpServletRequest.getSession().setAttribute(GlobalNames.CAN_CLEAR_FORM, "true");
/*     */         } else {
/* 302 */           paramHttpServletRequest.getSession().setAttribute(GlobalNames.CAN_CLEAR_FORM, "false");
/* 303 */         }  String str2 = MenuHelper.getNavigation(paramHttpServletRequest, localFunctionDTO.getFunctionid());
/* 304 */         if (str2 == null) {
/* 305 */           str2 = "";
/*     */         } else {
/* 307 */           paramHttpServletRequest.getSession().setAttribute(GlobalNames.NAVIGATION, str2);
/* 308 */         }  afterValidateAccessProcess(paramHttpServletRequest);
/*     */         break;
/*     */       } 
/*     */     } 
/* 312 */     if (!bool)
/* 313 */       doError(paramHttpServletRequest, "娌℃湁璁块棶鏉冮檺锛? + paramString); 
/* 314 */     return bool;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void afterValidateAccessProcess(HttpServletRequest paramHttpServletRequest) {}
/*     */ 
/*     */   
/*     */   public void doWizard(HttpServletRequest paramHttpServletRequest) {
/* 323 */     String str = paramHttpServletRequest.getParameter(GlobalNames.NEXT_WIZARD);
/* 324 */     if (str != null) {
/*     */       
/* 326 */       WizardURL localWizardURL = (WizardURL)paramHttpServletRequest.getSession().getAttribute(GlobalNames.WIZARD_URL);
/* 327 */       if (localWizardURL != null) {
/*     */         
/* 329 */         localWizardURL.addURL(str);
/*     */       }
/*     */       else {
/*     */         
/* 333 */         localWizardURL = new WizardURL(str);
/* 334 */         paramHttpServletRequest.getSession().setAttribute(GlobalNames.WIZARD_URL, localWizardURL);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\lbs\cp\webcontroller\Sicp3SafetyFilter.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
