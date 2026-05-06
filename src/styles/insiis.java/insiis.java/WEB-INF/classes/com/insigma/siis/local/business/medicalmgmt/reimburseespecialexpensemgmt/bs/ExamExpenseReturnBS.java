/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc77;
/*     */ import com.insigma.siis.local.module.medicalmgmt.examexpensereturn.ExamExpenseReturnDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.Date;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExamExpenseReturnBS
/*     */   extends BSSupport
/*     */ {
/*     */   public ExamExpenseReturnDTO getExpInfo(ExamExpenseReturnDTO examDTO) throws AppException {
/*  35 */     HBSession session = HBUtil.getHBSession();
/*  36 */     String sql = "from Kc77 a, Kb01 b ,Ac01 c where a.aaz107=b.aaz107 and a.aac001=c.aac001 ";
/*  37 */     if (examDTO.getAaz216() != null) {
/*  38 */       sql = String.valueOf(sql) + " and a.aaz216=" + examDTO.getAaz216();
/*     */     }
/*  40 */     if (examDTO.getAac001() != null) {
/*  41 */       sql = String.valueOf(sql) + " and a.aac001=" + examDTO.getAac001();
/*     */     }
/*  43 */     if (!examDTO.getAke010_str().equals("")) {
/*  44 */       sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(examDTO.getAke010_str());
/*     */     }
/*  46 */     if (!examDTO.getAke010_str().equals("")) {
/*  47 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(examDTO.getAke010_end());
/*     */     }
/*     */     
/*  50 */     if (!examDTO.getAke010_end().equals("")) {
/*  51 */       sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(examDTO.getAke010_end());
/*     */     }
/*  53 */     List<?> list = session.createQuery(sql).list();
/*  54 */     if (list.isEmpty()) {
/*  55 */       throw new AppException("鎵句笉鍒扮浉搴斾俊鎭?");
/*     */     }
/*  57 */     examDTO.setList(list);
/*  58 */     return examDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void expReturn(ExamExpenseReturnDTO examDTO) throws AppException {
/*  69 */     JSONArray jList = JSONArray.fromObject(examDTO.getGrid1Data());
/*  70 */     for (int i = 0; i < jList.size(); i++) {
/*  71 */       JSONObject jObj = jList.getJSONObject(i);
/*  72 */       boolean checked = jObj.getBoolean("check");
/*  73 */       if (checked) {
/*     */         
/*  75 */         Connection conn = HBUtil.getHBSession().connection();
/*     */         
/*     */         try {
/*  78 */           CallableStatement proc = conn.prepareCall("{call Sim_Examination.p_Settlementcancel(?,?,?,?,?,?) }");
/*     */           
/*  80 */           Long aaz216_tf = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ216")));
/*  81 */           proc.setLong(1, jObj.getLong("aaz216"));
/*  82 */           proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  83 */           proc.setLong(3, aaz216_tf.longValue());
/*  84 */           proc.setDate(4, new Date((new Date()).getTime()));
/*  85 */           proc.registerOutParameter(5, 4);
/*  86 */           proc.registerOutParameter(6, 12);
/*  87 */           proc.execute();
/*  88 */           Integer retcode = Integer.valueOf(proc.getInt(5));
/*  89 */           if (retcode.intValue() < 0) {
/*  90 */             throw new AppException(proc.getString(6));
/*     */           }
/*  92 */         } catch (SQLException e) {
/*  93 */           throw new AppException(e.toString());
/*     */         } 
/*     */ 
/*     */         
/*  97 */         HBSession sess = HBUtil.getHBSession();
/*     */         
/*  99 */         String s = "   from Kc77 a where aka077='1' and aaz285 =" + jObj.getLong("aaz216");
/*     */         
/* 101 */         List<Kc77> kc77List = sess.createQuery(s).list();
/* 102 */         if (kc77List.isEmpty()) {
/* 103 */           throw new AppException("閫€璐瑰紓甯?);
/*     */         }
/* 105 */         List<Kc77> kc77old = sess.createQuery("from Kc77 where aaz216=" + jObj.getLong("aaz216")).list();
/* 106 */         if (kc77old.isEmpty()) {
/* 107 */           throw new AppException("閫€璐瑰紓甯竜ld");
/*     */         }
/* 109 */         for (int j = 0; j < kc77List.size(); j++) {
/* 110 */           BusinessEventDTO eventDto = new BusinessEventDTO();
/* 111 */           Long aaz308 = null;
/* 112 */           eventDto.setAaz002(examDTO.getAaz002());
/* 113 */           eventDto.setAaz309("KC77");
/*     */           try {
/* 115 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 116 */           } catch (Exception e) {
/* 117 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 119 */           Kc77 kc77 = kc77List.get(j);
/* 120 */           Kc77 kc77new = new Kc77();
/* 121 */           sess.delete(kc77);
/* 122 */           CopyEventBeanExtends.copy(kc77, kc77new);
/* 123 */           sess.flush();
/* 124 */           kc77new.setAaz308(aaz308);
/* 125 */           kc77new.setAke010(((Kc77)kc77old.get(0)).getAke010());
/* 126 */           kc77new.setAkc194(((Kc77)kc77old.get(0)).getAkc194());
/* 127 */           kc77new.setAae013(String.valueOf(kc77new.getAae013()) + "涓績浜ゆ槗浣滃簾");
/* 128 */           sess.save(kc77new);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\ExamExpenseReturnBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
