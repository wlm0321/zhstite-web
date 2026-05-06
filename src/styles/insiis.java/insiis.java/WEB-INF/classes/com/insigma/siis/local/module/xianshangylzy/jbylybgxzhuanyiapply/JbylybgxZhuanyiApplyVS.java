/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.jbylybgxzhuanyiapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.task.taskdto.BJ8001DTO;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZY7100DTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableBS;
/*     */ import com.insigma.siis.local.module.xianshangylzy.jbylybgxzhuanyiapply.JbylybgxZhuanyiApplyDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Iterator;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class JbylybgxZhuanyiApplyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public JbylybgxZhuanyiApplyDTO getAGA001(String aac001) throws AppException {
/*  29 */     if (aac001.equals("") || aac001 == null) {
/*  30 */       throw new AppException("璇峰厛鎼滅储浜哄憳!");
/*     */     }
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     SQLQuery sQLQuery = sess.createSQLQuery("select aac003,aae135 from ac01 a where a.aac001=" + aac001 + " ");
/*  34 */     String aac003 = null;
/*  35 */     String aae135 = null;
/*  36 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/*  37 */     while (ite.hasNext()) {
/*  38 */       Object[] obj = ite.next();
/*  39 */       aac003 = (obj[0] == null) ? "" : obj[0].toString();
/*  40 */       aae135 = (obj[1] == null) ? "" : obj[1].toString();
/*     */     } 
/*     */     
/*  43 */     TaskTableBS Tbs = new TaskTableBS();
/*  44 */     Long aaz308 = Tbs.getaaz308();
/*  45 */     BJ8001DTO BJdto = new BJ8001DTO();
/*  46 */     BJdto.setDeptld("001008004008155");
/*  47 */     BJdto.setAreacode("330499");
/*  48 */     BJdto.setServicecodeld("鍏叡鏈嶅姟-00512-002");
/*  49 */     BJdto.setApplyname(aac003);
/*  50 */     BJdto.setApplicantuid(aac003);
/*  51 */     BJdto.setApplycardtype("31");
/*  52 */     BJdto.setApplycardnumber(aae135);
/*  53 */     BJdto.setVctype("1");
/*  54 */     BJdto.setBustype("0");
/*  55 */     BJdto.setRelbusid("");
/*  56 */     BJdto.setApplyform("1");
/*  57 */     BJdto.setMemo("");
/*  58 */     BJdto.setAaz308(aaz308);
/*  59 */     BJdto.setOperatorcode("330499");
/*  60 */     Tbs.Save_Bj8001(BJdto);
/*     */     
/*  62 */     String aga001 = Tbs.getAGA001(aaz308.toString());
/*     */ 
/*     */     
/*  65 */     JbylybgxZhuanyiApplyDTO jbDto = new JbylybgxZhuanyiApplyDTO();
/*  66 */     jbDto.setAga001(aga001);
/*  67 */     jbDto.setAaz308(aaz308.toString());
/*  68 */     return jbDto;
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
/*     */   public String save(JbylybgxZhuanyiApplyDTO dto) throws AppException {
/*  81 */     Long aaz002 = BusinessLogBS.initializeBusLog("A16929", "1");
/*  82 */     ZY7100DTO zydto = new ZY7100DTO();
/*  83 */     zydto.setAga001(dto.getAga001());
/*  84 */     zydto.setAab031(dto.getAab031());
/*  85 */     zydto.setAaa027(dto.getAaa027());
/*  86 */     zydto.setAac002(dto.getAae135());
/*  87 */     zydto.setAac003(dto.getAac003());
/*  88 */     zydto.setAae005(dto.getAae005());
/*  89 */     zydto.setAae100("1");
/*     */     
/*  91 */     zydto.setBke420("21");
/*  92 */     zydto.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  93 */     zydto.setAae013(dto.getAae013());
/*  94 */     zydto.setAaz308(Long.valueOf(Long.parseLong(dto.getAaz308())));
/*  95 */     (new TaskTableBS()).SaveZy_7100(zydto);
/*     */     
/*  97 */     String Retcode = (new TaskTableBS()).jy7100(dto.getAaz308());
/*     */ 
/*     */     
/* 100 */     if (!Retcode.equals("0")) {
/* 101 */       (new TaskTableBS()).jy8002(dto.getAga001());
/*     */     }
/* 103 */     if (!Retcode.equals("0")) {
/* 104 */       HBSession sess = HBUtil.getHBSession();
/* 105 */       SQLQuery sQLQuery = sess.createSQLQuery("select sbyy from task.zy_7100 a where a.aaz308=" + dto.getAaz308() + " ");
/* 106 */       String sbyy = sQLQuery.list().toString();
/*     */       
/* 108 */       throw new AppException("杞Щ鎺ョ画绾夸笂鐢宠澶辫触!+" + sbyy);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     return Retcode;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylzy\jbylybgxzhuanyiapply\JbylybgxZhuanyiApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
