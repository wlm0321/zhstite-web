/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbnewinsurequery;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbnewinsurequery.JBNewInsureQueryDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class JBNewInsureQueryVS
/*     */   extends VSSupport {
/*     */   public List<JBNewInsureQueryDTO> getpeople(JBNewInsureQueryDTO dto) throws AppException {
/*  15 */     String sql = new String();
/*  16 */     List<JBNewInsureQueryDTO> dtolst = new ArrayList<JBNewInsureQueryDTO>();
/*  17 */     HBSession sess = HBUtil.getHBSession();
/*  18 */     if (dto.getYwlx().equalsIgnoreCase("1")) {
/*  19 */       sql = "from Ac56 a, Operationaudit o, SbdsUserlog s, Ac22 c, Ac01 d,Ab01 e,Ae10 f,Sysuser ss where s.functionid  =  '6fa274bfb85e7ce540b9b6eaa408526e' and eae024 = '0' and a.aaz308 = c.aaz308 and s.aae011 = ss.username and o.opseno = s.opseno and c.aac001 = d.aac001 and o.seno = a.aaz002  and c.aaz001 = e.aaz001 and e.aaz001= f.aaz001";
/*     */ 
/*     */       
/*  22 */       if (dto.getAae041() != null && !dto.getAae041().equalsIgnoreCase("")) {
/*  23 */         if (dto.getAae042() != null && !dto.getAae042().equalsIgnoreCase("")) {
/*  24 */           sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '" + dto.getAae041() + "' AND '" + dto.getAae042() + "'";
/*     */         } else {
/*  26 */           sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '" + dto.getAae041() + "' AND '99999999'";
/*     */         }
/*     */       
/*  29 */       } else if (dto.getAae042() != null && !dto.getAae042().equalsIgnoreCase("")) {
/*  30 */         sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '" + dto.getAae042() + "'";
/*     */       } else {
/*  32 */         sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(a.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '99999999'";
/*     */       } 
/*     */       
/*  35 */       if (dto.getAab301() != null && !dto.getAab301().equalsIgnoreCase("")) {
/*  36 */         sql = String.valueOf(sql) + " AND f.aab301 ='" + dto.getAab301() + "'";
/*     */       }
/*  38 */       if (dto.getAab004() != null && !dto.getAab004().equalsIgnoreCase("")) {
/*  39 */         sql = String.valueOf(sql) + " AND f.aab004 like'%" + dto.getAab004() + "%'";
/*     */       }
/*  41 */       if (dto.getAac013() != null && !dto.getAac013().equalsIgnoreCase("")) {
/*  42 */         sql = String.valueOf(sql) + " AND c.aac013 = " + dto.getAac013();
/*     */       }
/*  44 */       if (dto.getOperatorname() != null && !dto.getOperatorname().equalsIgnoreCase("")) {
/*  45 */         sql = String.valueOf(sql) + " AND ss.operatorname = '" + dto.getOperatorname() + "'";
/*     */       }
/*  47 */       if (dto.getAaz289() != null && !dto.getAaz289().equalsIgnoreCase("")) {
/*  48 */         sql = String.valueOf(sql) + " AND c.aaz289 = " + dto.getAaz289();
/*     */       }
/*  50 */       if (dto.getAae002() != null && !dto.getAae002().equalsIgnoreCase("")) {
/*  51 */         sql = String.valueOf(sql) + "AND a.aae002 = " + dto.getAae002();
/*     */       }
/*  53 */       List<?> queryList = sess.createQuery(sql).list();
/*  54 */       if (queryList.isEmpty()) {
/*  55 */         throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */       }
/*     */ 
/*     */       
/*  59 */       for (int i = 0; i < queryList.size(); i++) {
/*  60 */         JBNewInsureQueryDTO jbDTO = new JBNewInsureQueryDTO();
/*  61 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], jbDTO);
/*  62 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], jbDTO);
/*  63 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], jbDTO);
/*  64 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], jbDTO);
/*  65 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], jbDTO);
/*  66 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[5], jbDTO);
/*  67 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[6], jbDTO);
/*  68 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[7], jbDTO);
/*  69 */         dtolst.add(jbDTO);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  74 */     if (dto.getYwlx().equalsIgnoreCase("2")) {
/*  75 */       sql = "from Ac56 a, Operationaudit o, SbdsUserlog s, Ac20 c, Ac01 d,Ab01 e,Ae10 f,Sysuser ss where s.functionid  =  '6fa274bfb85e7ce540b9b6eaa408526e' and eae024 = '0' and a.aaz308 = c.aaz308 and s.aae011 = ss.username and o.opseno = s.opseno and c.aac001 = d.aac001 and o.seno = a.aaz002  and c.aaz001 = e.aaz001 and e.aaz001= f.aaz001";
/*     */ 
/*     */       
/*  78 */       if (dto.getAae041() != null && !dto.getAae041().equalsIgnoreCase("")) {
/*  79 */         if (dto.getAae042() != null && !dto.getAae042().equalsIgnoreCase("")) {
/*  80 */           sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(c.aae036,'YYYYMMDD'),0,8) BETWEEN '" + dto.getAae041() + "' AND '" + dto.getAae042() + "'";
/*     */         } else {
/*  82 */           sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(c.aae036,'YYYYMMDD'),0,8) BETWEEN '" + dto.getAae041() + "' AND '99999999'";
/*     */         }
/*     */       
/*  85 */       } else if (dto.getAae042() != null && !dto.getAae042().equalsIgnoreCase("")) {
/*  86 */         sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(c.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '" + dto.getAae042() + "'";
/*     */       } else {
/*  88 */         sql = String.valueOf(sql) + " and SUBSTR(TO_CHAR(c.aae036,'YYYYMMDD'),0,8) BETWEEN '00000000' AND '99999999'";
/*     */       } 
/*     */       
/*  91 */       if (dto.getAab301() != null && !dto.getAab301().equalsIgnoreCase("")) {
/*  92 */         sql = String.valueOf(sql) + " AND d.aab301 ='" + dto.getAab301() + "'";
/*     */       }
/*  94 */       if (dto.getAab004() != null && !dto.getAab004().equalsIgnoreCase("")) {
/*  95 */         sql = String.valueOf(sql) + " AND f.aab004 like'%" + dto.getAab004() + "%'";
/*     */       }
/*  97 */       if (dto.getAac013() != null && !dto.getAac013().equalsIgnoreCase("")) {
/*  98 */         sql = String.valueOf(sql) + " AND c.aac013 = " + dto.getAac013();
/*     */       }
/* 100 */       if (dto.getOperatorname() != null && !dto.getOperatorname().equalsIgnoreCase("")) {
/* 101 */         sql = String.valueOf(sql) + " AND ss.operatorname = '" + dto.getOperatorname() + "'";
/*     */       }
/* 103 */       if (dto.getAaz289() != null && !dto.getAaz289().equalsIgnoreCase("")) {
/* 104 */         sql = String.valueOf(sql) + " AND c.aaz289 = " + dto.getAaz289();
/*     */       }
/* 106 */       if (dto.getAae002() != null && !dto.getAae002().equalsIgnoreCase("")) {
/* 107 */         sql = String.valueOf(sql) + "AND c.aae002 = " + dto.getAae002();
/*     */       }
/* 109 */       if (dto.getEac068() != null && !dto.getEac068().equalsIgnoreCase(""))
/*     */       {
/* 111 */         sql = String.valueOf(sql) + "AND d.eac068 = '" + dto.getEac068() + "'";
/*     */       }
/* 113 */       List<?> queryList = sess.createQuery(sql).list();
/* 114 */       if (queryList.isEmpty()) {
/* 115 */         throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */       }
/*     */ 
/*     */       
/* 119 */       for (int i = 0; i < queryList.size(); i++) {
/* 120 */         JBNewInsureQueryDTO jbDTO = new JBNewInsureQueryDTO();
/* 121 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], jbDTO);
/* 122 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], jbDTO);
/* 123 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], jbDTO);
/* 124 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], jbDTO);
/* 125 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], jbDTO);
/* 126 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[5], jbDTO);
/* 127 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[6], jbDTO);
/* 128 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[7], jbDTO);
/* 129 */         dtolst.add(jbDTO);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 135 */     return dtolst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbnewinsurequery\JBNewInsureQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
