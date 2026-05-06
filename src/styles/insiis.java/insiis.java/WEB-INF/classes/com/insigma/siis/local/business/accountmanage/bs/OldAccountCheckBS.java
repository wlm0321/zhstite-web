/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAccountCheckDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ica9;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class OldAccountCheckBS
/*     */   extends BSSupport {
/*     */   List<OldAccountCheckDTO> list;
/*     */   
/*     */   public Long getInsureInfo(Long aac001) throws AppException {
/*  24 */     HBSession session = HBUtil.getHBSession();
/*  25 */     Query query = session.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='11'").setLong("aac001", aac001.longValue());
/*  26 */     List<Ac02> list_ac02 = query.list();
/*  27 */     if (list_ac02.size() < 1) {
/*  28 */       throw new AppException("璇ヤ汉鍛樻病鏈変簨涓氬吇鑰侀櫓绉嶏紒");
/*     */     }
/*     */     
/*  31 */     Ac02 ac02 = list_ac02.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  38 */     return ac02.getAaz159();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAccountCheckDTO> getAccountInfo(Long aac001) throws AppException {
/*  45 */     HBSession session = HBUtil.getHBSession();
/*  46 */     Query query = session.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140='11'").setLong("aac001", aac001.longValue());
/*  47 */     List<Ac02> list_ac02 = query.list();
/*  48 */     if (list_ac02.size() < 1) {
/*  49 */       throw new AppException("璇ヤ汉鍛樻病鏈変簨涓氬吇鑰侀櫓绉嶏紒");
/*     */     }
/*     */     
/*  52 */     Ac02 ac02 = list_ac02.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  60 */     SQLQuery sqlquery = session.createSQLQuery("select aae001,aic080,aic079, xtbj, xzqsf, abs(xzqsf - xtbj) xzqcy, sjsf, abs(sjsf - xtbj) sjcq  ,aac001,aaz159 from (select aae001, aic080, aic079, aae262 + aae264 xtbj,case when aae001 = 1993 then aic079 * 0  when aae001 = 1994 then aic079 * 0 when aae001 = 1995 then aic079 * 0 when aae001 = 1996 then aic079 * 5 when aae001 = 1997 then aic079 * 5 when aae001 = 1998 then aic079 * 5 * (1 + 4.5) when aae001 = 1999 then aic079 * 5 * (1 + 4.5) when aae001 = 2000 then (aic079 * 5 * (1 + 4.5) + aic080 * 0.11) / 2 when aae001 >= 2001 then aic080 * 0.11 else 0 end xzqsf,case when aae001 = 1993 then aic079 * 4 when aae001 = 1994 then aic079 * 4 when aae001 = 1995 then aic079 * 4 when aae001 = 1996 then aic079 * 4 when aae001 = 1997 then aic080 * 0.02 when aae001 >= 1998 then aic080 * 0.11 else 0 end sjsf,aac001,aaz159 from ic02 where aac001=" + 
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
/*  71 */         aac001 + " and aaz159=" + ac02.getAaz159() + " and aaa119 = '11' and aae001 between 1993 and 2003) order by aae001");
/*  72 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  73 */     if (!ite.hasNext()) {
/*  74 */       throw new AppException("璇ヤ汉鍛樻病鏈?993骞磋嚦2003骞翠簨涓氬吇鑰佷釜浜鸿处鎴?);
/*     */     }
/*  76 */     List<OldAccountCheckDTO> list = new ArrayList<OldAccountCheckDTO>();
/*  77 */     while (ite.hasNext()) {
/*  78 */       OldAccountCheckDTO dto = new OldAccountCheckDTO();
/*  79 */       Object[] obj = ite.next();
/*  80 */       dto.setAae001(Long.valueOf(obj[0].toString()));
/*  81 */       dto.setAic080(Double.valueOf(obj[1].toString()));
/*  82 */       dto.setAic079(Long.valueOf(obj[2].toString()));
/*  83 */       dto.setXtbj(Double.valueOf(obj[3].toString()));
/*  84 */       dto.setXzqsf(Double.valueOf(obj[4].toString()));
/*  85 */       dto.setXzqcy(Double.valueOf(obj[5].toString()));
/*  86 */       dto.setSjsf(Double.valueOf(obj[6].toString()));
/*  87 */       dto.setSjcy(Double.valueOf(obj[7].toString()));
/*  88 */       dto.setAac001(Long.valueOf(obj[8].toString()));
/*  89 */       dto.setAaz159(Long.valueOf(obj[9].toString()));
/*  90 */       list.add(dto);
/*     */     } 
/*  92 */     return list;
/*     */   }
/*     */   
/*     */   public void save(Long aaz002) throws AppException {
/*  96 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  98 */     Long aae002 = (new SysCal()).getOpym();
/*  99 */     for (OldAccountCheckDTO dto : this.list) {
/* 100 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA9");
/* 101 */       Ica9 ica9 = new Ica9();
/* 102 */       BeanUtil.propertyCopy(dto, ica9);
/* 103 */       ica9.setAaz002(aaz002);
/* 104 */       ica9.setAaz308(aaz308);
/* 105 */       ica9.setAae002(aae002);
/* 106 */       sess.save(ica9);
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<OldAccountCheckDTO> getList() {
/* 111 */     return this.list;
/*     */   }
/*     */   
/*     */   public void setList(List<OldAccountCheckDTO> list) {
/* 115 */     this.list = list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldAccountCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
