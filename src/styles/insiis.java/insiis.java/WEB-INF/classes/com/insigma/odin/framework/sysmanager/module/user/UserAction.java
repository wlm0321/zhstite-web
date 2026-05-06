/*     */ package WEB.com.insigma.odin.framework.sysmanager.module.user;
/*     */ 
/*     */ import com.insigma.odin.framework.ActionSupport;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.ICommand;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.persistence.TransactionManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.user.UserDTO;
/*     */ import com.insigma.odin.framework.sysmanager.module.user.UserForm;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.GlobalNames;
/*     */ import com.insigma.siis.local.business.common.entity.SysUserPwdLog;
/*     */ import com.lbs.cp.sysmanager.user.bp.UserBSImp;
/*     */ import com.lbs.cp.sysmanager.user.bp.UserDTO;
/*     */ import com.lbs.cp.util.SysManagerUtil;
/*     */ import com.lbs.leaf.CurrentUser;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpServletResponse;
/*     */ import org.apache.struts.action.ActionForm;
/*     */ import org.apache.struts.action.ActionForward;
/*     */ import org.apache.struts.action.ActionMapping;
/*     */ import org.hibernate.Transaction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UserAction
/*     */   extends ActionSupport
/*     */ {
/*     */   public ActionForward addOrEditUser(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  55 */     UserForm userForm = (UserForm)form;
/*  56 */     UserDTO userDto = new UserDTO();
/*  57 */     BeanUtil.propertyCopy(userForm, userDto);
/*  58 */     userDto.setCreator(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     try {
/*  60 */       Boolean result = (Boolean)TransactionManager.trans((ICommand)new Object(this, userDto));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  65 */       doSuccess(request, "鎴愬姛锛?, result);
/*  66 */     } catch (AppException e) {
/*  67 */       doError(request, e);
/*     */     } 
/*  69 */     return ajaxResponse(request, response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionForward delete(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
/*  83 */     String userId = request.getParameter("userId");
/*     */     try {
/*  85 */       Boolean result = (Boolean)TransactionManager.trans((ICommand)new Object(this, userId));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  90 */       doSuccess(request, "鍒犻櫎鐢ㄦ埛淇℃伅鎴愬姛锛?, result);
/*  91 */     } catch (AppException e) {
/*  92 */       doError(request, e);
/*     */     } 
/*  94 */     return ajaxResponse(request, response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionForward alterPassword(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws AppException {
/* 109 */     UserDTO ud = new UserDTO();
/* 110 */     BeanUtil.propertyCopy(form, ud);
/* 111 */     CurrentUser cu = (CurrentUser)request.getSession().getAttribute(GlobalNames.CURRENT_USER);
/* 112 */     String username = cu.getUser().getUsername();
/* 113 */     if (!SysManagerUtil.isAdmin(username) && !username.equals(ud.getUsername())) {
/*     */       
/* 115 */       doError(request, new AppException("涓嶈兘淇敼鍏跺畠鐢ㄦ埛鐨勫瘑鐮侊紒"));
/*     */     } else {
/* 117 */       (new UserBSImp()).alterPassword(ud);
/* 118 */       Transaction trans = null;
/*     */       try {
/* 120 */         HBSession sess = HBUtil.getHBSession();
/* 121 */         trans = sess.getSession().beginTransaction();
/* 122 */         SysUserPwdLog sysUserPwdLog = new SysUserPwdLog();
/* 123 */         sysUserPwdLog.setUserid(cu.getUser().getUserid());
/* 124 */         sysUserPwdLog.setUpdatetime(new Date());
/* 125 */         sess.saveOrUpdate(sysUserPwdLog);
/* 126 */         trans.commit();
/* 127 */         doSuccess(request, "瀵嗙爜淇敼鎴愬姛锛?, "1");
/* 128 */       } catch (Exception e) {
/* 129 */         if (trans != null) {
/* 130 */           trans.rollback();
/*     */         }
/* 132 */         doError(request, new AppException(e.toString()));
/*     */       } 
/*     */     } 
/* 135 */     return ajaxResponse(request, response);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionForward resetUserPassword(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws AppException {
/* 151 */     String userid = request.getParameter("userid");
/*     */     try {
/* 153 */       (new UserBSImp()).passwdReset(userid);
/* 154 */       doSuccess(request, "閲嶇疆瀵嗙爜鎴愬姛锛?, "1");
/* 155 */     } catch (Exception e) {
/* 156 */       doError(request, new AppException(e.toString()));
/*     */     } 
/* 158 */     return ajaxResponse(request, response);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\odin\framework\sysmanager\modul\\user\UserAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
