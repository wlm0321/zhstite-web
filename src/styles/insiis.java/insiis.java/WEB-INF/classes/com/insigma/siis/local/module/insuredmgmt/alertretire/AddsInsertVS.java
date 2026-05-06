/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretire;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class AddsInsertVS
/*     */   extends VSSupport {
/*     */   public void saveInsert() throws AppException {
/*  22 */     HBSession session = HBUtil.getHBSession();
/*  23 */     SysCal syscal = new SysCal();
/*  24 */     StringBuffer sql = new StringBuffer();
/*  25 */     sql.append("select c.aaz001,b.aac001 from TT a,ac01 b,ab01 c where a.eac001=b.eac001 and c.aab001=a.aab001");
/*  26 */     CommonQueryBS query = new CommonQueryBS();
/*  27 */     query.setConnection(session.connection());
/*  28 */     query.setQuerySQL(sql.toString());
/*  29 */     Vector<?> vector = query.query();
/*  30 */     Iterator<?> iterator = vector.iterator();
/*  31 */     List<Ac20> list = new ArrayList<Ac20>();
/*  32 */     if (iterator.hasNext()) {
/*  33 */       while (iterator.hasNext()) {
/*  34 */         Ac20 dto = new Ac20();
/*  35 */         HashMap tmp = (HashMap)iterator.next();
/*  36 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  37 */         list.add(dto);
/*     */       } 
/*     */     }
/*     */     
/*  41 */     if (list != null && !list.isEmpty()) {
/*  42 */       for (int i = 0; i < list.size(); i++) {
/*  43 */         Long aac001 = ((Ac20)list.get(i)).getAac001();
/*  44 */         Long aaz001 = ((Ac20)list.get(i)).getAaz001();
/*  45 */         List<Ac02> ac02Lst = checkAac001(aac001);
/*  46 */         if (ac02Lst == null || ac02Lst.isEmpty()) {
/*  47 */           Ac02 ac02 = new Ac02();
/*  48 */           Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  49 */           ac02.setAaz159(aaz159);
/*  50 */           ac02.setAaz308(Long.valueOf(0L));
/*  51 */           ac02.setEaz132("1");
/*  52 */           ac02.setAaa027("330400");
/*  53 */           ac02.setAac001(aac001);
/*  54 */           ac02.setAae140("20");
/*  55 */           Long aae030 = checkAae030(aac001);
/*  56 */           ac02.setAae030(syscal.getOpym());
/*  57 */           ac02.setAic001(Long.valueOf(0L));
/*  58 */           ac02.setAac033(aae030);
/*  59 */           ac02.setAae206(aae030);
/*  60 */           ac02.setEac070("2");
/*  61 */           ac02.setAac008("1");
/*  62 */           ac02.setAab050(aae030);
/*  63 */           ac02.setAae011("wangh");
/*  64 */           ac02.setAae036(HBUtil.getSysdate());
/*  65 */           ac02.setEac086("1");
/*  66 */           ac02.setAae002(syscal.getOpym());
/*  67 */           session.save(ac02);
/*     */ 
/*     */           
/*  70 */           Ac20 ac20 = new Ac20();
/*  71 */           ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/*  72 */           ac20.setAaz159(aaz159);
/*  73 */           ac20.setAaz308(Long.valueOf(0L));
/*  74 */           ac20.setEaz132("1");
/*  75 */           ac20.setAaa027("330400");
/*  76 */           ac20.setAaz001(aaz001);
/*  77 */           ac20.setAac001(aac001);
/*  78 */           ac20.setAae140("20");
/*  79 */           ac20.setEac066("10");
/*  80 */           ac20.setAac013("2");
/*  81 */           ac20.setAaz289(Long.valueOf("2007"));
/*  82 */           ac20.setAab033("2");
/*  83 */           ac20.setAae030(syscal.getOpym());
/*  84 */           ac20.setAic020(Double.valueOf("2112"));
/*  85 */           ac20.setAac031("1");
/*  86 */           ac20.setAae011("wangh");
/*  87 */           ac20.setAae036(HBUtil.getSysdate());
/*  88 */           ac20.setEzd001("29");
/*  89 */           ac20.setAae002(syscal.getOpym());
/*  90 */           session.save(ac20);
/*     */ 
/*     */           
/*  93 */           Ac02 ac02_1 = new Ac02();
/*  94 */           Long aaz159_1 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  95 */           ac02_1.setAaz159(aaz159_1);
/*  96 */           ac02_1.setAaz308(Long.valueOf(0L));
/*  97 */           ac02_1.setEaz132("1");
/*  98 */           ac02_1.setAaa027("330400");
/*  99 */           ac02_1.setAac001(aac001);
/* 100 */           ac02_1.setAae140("21");
/* 101 */           ac02_1.setAae030(syscal.getOpym());
/* 102 */           ac02_1.setAic001(Long.valueOf(0L));
/* 103 */           ac02_1.setAac033(aae030);
/* 104 */           ac02_1.setAae206(aae030);
/* 105 */           ac02_1.setEac070("2");
/* 106 */           ac02_1.setAac008("1");
/* 107 */           ac02_1.setAab050(aae030);
/* 108 */           ac02_1.setAae011("wangh");
/* 109 */           ac02_1.setAae036(HBUtil.getSysdate());
/* 110 */           ac02_1.setEac086("1");
/* 111 */           ac02_1.setAae002(syscal.getOpym());
/* 112 */           session.save(ac02_1);
/*     */ 
/*     */           
/* 115 */           Ac20 ac20_1 = new Ac20();
/* 116 */           ac20_1.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 117 */           ac20_1.setAaz159(aaz159_1);
/* 118 */           ac20_1.setAaz308(Long.valueOf(0L));
/* 119 */           ac20_1.setEaz132("1");
/* 120 */           ac20_1.setAaa027("330400");
/* 121 */           ac20_1.setAaz001(aaz001);
/* 122 */           ac20_1.setAac001(aac001);
/* 123 */           ac20_1.setAae140("21");
/* 124 */           ac20_1.setEac066("10");
/* 125 */           ac20_1.setAac013("2");
/* 126 */           ac20_1.setAaz289(Long.valueOf("2102"));
/* 127 */           ac20_1.setAab033("2");
/* 128 */           ac20_1.setAae030(syscal.getOpym());
/* 129 */           ac20_1.setAic020(Double.valueOf("2112"));
/* 130 */           ac20_1.setAac031("1");
/* 131 */           ac20_1.setAae011("wangh");
/* 132 */           ac20_1.setAae036(HBUtil.getSysdate());
/* 133 */           ac20_1.setEzd001("29");
/* 134 */           ac20_1.setAae002(syscal.getOpym());
/* 135 */           session.save(ac20_1);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 142 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac02> checkAac001(Long aac001) throws AppException {
/* 148 */     HBSession session = HBUtil.getHBSession();
/* 149 */     Query query_ac02 = session.createQuery("from Ac02 where  aac001=:aac001  and aae140='20' and aac008='1'");
/* 150 */     query_ac02.setLong("aac001", aac001.longValue());
/* 151 */     List<Ac02> ac02Lst = query_ac02.list();
/* 152 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 153 */       return ac02Lst;
/*     */     }
/* 155 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long checkAae030(Long aac001) throws AppException {
/* 161 */     HBSession session = HBUtil.getHBSession();
/* 162 */     SysCal syscal = new SysCal();
/* 163 */     Query query_ac02 = session.createQuery("from Ac02 where  aac001=:aac001 and aae140='10'  and aac008='1'");
/* 164 */     query_ac02.setLong("aac001", aac001.longValue());
/* 165 */     List<Ac02> ac02Lst = query_ac02.list();
/* 166 */     if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 167 */       return Long.valueOf(((Ac02)ac02Lst.get(0)).getAae030().toString().substring(0, 6));
/*     */     }
/* 169 */     return syscal.getOpym();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretire\AddsInsertVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
