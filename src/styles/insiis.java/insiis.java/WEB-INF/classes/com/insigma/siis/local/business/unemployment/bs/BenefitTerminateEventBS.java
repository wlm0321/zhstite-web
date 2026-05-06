/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysuser;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPauseDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPayInfoDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentProlongInfoDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc20;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca4;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca4Id;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca8;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jcb1;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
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
/*     */ public class BenefitTerminateEventBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   public UnemploymentPauseDTO canChange(Long aac001) throws AppException {
/*  49 */     String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*  51 */     String hql11 = "from Sysuser  where username=:username";
/*  52 */     Query query111 = sess.createQuery(hql11);
/*  53 */     query111.setString("username", username);
/*  54 */     Sysuser sysuser = (Sysuser)query111.uniqueResult();
/*     */     
/*  56 */     String hql = "from Jc10  where aac001=:aac001";
/*  57 */     Query query11 = sess.createQuery(hql);
/*  58 */     query11.setLong("aac001", aac001.longValue());
/*  59 */     Jc10 jc10 = (Jc10)query11.uniqueResult();
/*  60 */     if (sysuser.getEmpid() != null && 
/*  61 */       jc10.getEab036() != null && 
/*  62 */       !sysuser.getEmpid().equals(jc10.getEab036())) {
/*  63 */       throw new AppException("璇ヤ汉鍛樹笉灞炰簬璇ヨ閬?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  68 */     SysCal syscal = new SysCal();
/*     */     
/*  70 */     Query queryAc82 = HBUtil.getHBSession().createQuery("from Ac82 where aac001=:aac001 and eae003='50' and eae014='0'  and aae002=:aae002 ");
/*  71 */     queryAc82.setLong("aac001", aac001.longValue());
/*  72 */     queryAc82.setLong("aae002", (new Long(DateUtil.getYM(syscal.getSysdate()).intValue())).longValue());
/*  73 */     List<Ac82> Ac82List = queryAc82.list();
/*  74 */     if (!Ac82List.isEmpty()) {
/*  75 */       throw new AppException("璇ユ湀宸茬粡璁拌处锛岃鍥為€€璁拌处鍚庡啀璇曪紒");
/*     */     }
/*     */     
/*  78 */     Query queryAc60 = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('50')");
/*  79 */     queryAc60.setLong("aac001", aac001.longValue());
/*  80 */     List<Ac60> Ac60Lst = queryAc60.list();
/*  81 */     if (Ac60Lst.isEmpty()) {
/*  82 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     Long eae007 = ((Ac60)Ac60Lst.get(0)).getEae007();
/*  89 */     Long eae008 = ((Ac60)Ac60Lst.get(0)).getEae008();
/*  90 */     int eac061 = DateUtil.getYM(HBUtil.getSysdate()).intValue();
/*     */ 
/*     */     
/*  93 */     Query queryAc01 = HBUtil.getHBSession().createQuery("from Ac01 where aac001=:aac001");
/*  94 */     queryAc01.setLong("aac001", aac001.longValue());
/*  95 */     List<Ac01> Ac01List = queryAc01.list();
/*  96 */     if (Ac01List.isEmpty()) {
/*  97 */       throw new AppException("鏃犺浜哄憳鐨勫熀纭€妗ｆ锛?);
/*     */     }
/*  99 */     String aac003 = ((Ac01)Ac01List.get(0)).getAac003();
/* 100 */     String aae135 = ((Ac01)Ac01List.get(0)).getAae135();
/*     */     
/* 102 */     Query queryJc10 = HBUtil.getHBSession().createQuery("from Jc10 where aac001=:aac001");
/* 103 */     queryJc10.setLong("aac001", aac001.longValue());
/* 104 */     List<Jc10> Jc10Lst = queryJc10.list();
/* 105 */     if (Jc10Lst.isEmpty()) {
/* 106 */       throw new AppException("鏃犺浜哄憳鐨勫け涓氭。妗堬紒");
/*     */     }
/*     */     
/* 109 */     Long ajc097 = ((Jc10)Jc10Lst.get(0)).getAjc097();
/* 110 */     String ejc001 = ((Jc10)Jc10Lst.get(0)).getEjc001();
/*     */     
/* 112 */     UnemploymentPauseDTO unemploymentPauseDTO = new UnemploymentPauseDTO();
/* 113 */     unemploymentPauseDTO.setAaz001(((Ac60)Ac60Lst.get(0)).getAaz001());
/* 114 */     unemploymentPauseDTO.setAaz159(((Ac60)Ac60Lst.get(0)).getAaz159());
/* 115 */     unemploymentPauseDTO.setEab036(((Jc10)Jc10Lst.get(0)).getEab036());
/* 116 */     unemploymentPauseDTO.setEjc001(ejc001);
/* 117 */     unemploymentPauseDTO.setEac061(eac061);
/*     */     
/* 119 */     List<UnemploymentPayInfoDTO> list = new ArrayList<UnemploymentPayInfoDTO>();
/* 120 */     Query queryJcb1 = HBUtil.getHBSession().createQuery("from Jcb1 a where a.aac001=:aac001 and a.aae002>=" + eae007 + 
/* 121 */         " and a.aae002<=" + eae008 + " order by a.aae002");
/* 122 */     queryJcb1.setLong("aac001", aac001.longValue());
/* 123 */     List<Jcb1> Jcb1List = queryJcb1.list();
/*     */     
/* 125 */     Query queryJca4 = HBUtil.getHBSession().createQuery("from Jca4 a where a.id.aac001=:aac001 and a.aae002>=" + eae007 + 
/* 126 */         " and a.aae002<=" + eae008 + " order by a.aae002");
/* 127 */     queryJca4.setLong("aac001", aac001.longValue());
/* 128 */     List<Jca4> Jca4List = queryJca4.list();
/*     */     
/* 130 */     if (Jca4List.isEmpty()) {
/* 131 */       for (Jcb1 jcb1 : Jcb1List) {
/* 132 */         UnemploymentPayInfoDTO unemploymentPayInfoDTO = new UnemploymentPayInfoDTO();
/* 133 */         unemploymentPayInfoDTO.setEjc016("01");
/* 134 */         unemploymentPayInfoDTO.setAac003(aac003);
/* 135 */         unemploymentPayInfoDTO.setAae002(jcb1.getAae002());
/* 136 */         unemploymentPayInfoDTO.setAae135(aae135);
/* 137 */         unemploymentPayInfoDTO.setAjc097(ajc097);
/* 138 */         unemploymentPayInfoDTO.setEae007(eae007);
/* 139 */         unemploymentPayInfoDTO.setEae008(eae008);
/* 140 */         unemploymentPayInfoDTO.setEjc001(ejc001);
/* 141 */         list.add(unemploymentPayInfoDTO);
/*     */       } 
/*     */     } else {
/* 144 */       for (Jcb1 jcb1 : Jcb1List) {
/* 145 */         String ejc016 = null;
/* 146 */         int X = jcb1.getAae002().intValue();
/* 147 */         int flag = 0;
/* 148 */         for (Jca4 Jca4 : Jca4List) {
/* 149 */           if (X == Jca4.getAae002().intValue()) {
/* 150 */             flag = 1;
/* 151 */             ejc016 = Jca4.getEjc016();
/*     */             break;
/*     */           } 
/*     */         } 
/* 155 */         UnemploymentPayInfoDTO unemploymentPayInfoDTO = new UnemploymentPayInfoDTO();
/* 156 */         if (flag == 0) {
/* 157 */           unemploymentPayInfoDTO.setEjc016("01");
/* 158 */           unemploymentPayInfoDTO.setAac003(aac003);
/* 159 */           unemploymentPayInfoDTO.setAae002(jcb1.getAae002());
/* 160 */           unemploymentPayInfoDTO.setAae135(aae135);
/* 161 */           unemploymentPayInfoDTO.setAjc097(ajc097);
/* 162 */           unemploymentPayInfoDTO.setEae007(eae007);
/* 163 */           unemploymentPayInfoDTO.setEae008(eae008);
/* 164 */           unemploymentPayInfoDTO.setEjc001(ejc001);
/* 165 */           list.add(unemploymentPayInfoDTO); continue;
/* 166 */         }  if (flag == 1) {
/* 167 */           unemploymentPayInfoDTO.setEjc016(ejc016);
/* 168 */           unemploymentPayInfoDTO.setAac003(aac003);
/* 169 */           unemploymentPayInfoDTO.setAae002(jcb1.getAae002());
/* 170 */           unemploymentPayInfoDTO.setAae135(aae135);
/* 171 */           unemploymentPayInfoDTO.setAjc097(ajc097);
/* 172 */           unemploymentPayInfoDTO.setEae007(eae007);
/* 173 */           unemploymentPayInfoDTO.setEae008(eae008);
/* 174 */           unemploymentPayInfoDTO.setEjc001(ejc001);
/* 175 */           list.add(unemploymentPayInfoDTO);
/*     */         } 
/*     */       } 
/*     */     } 
/* 179 */     unemploymentPauseDTO.setList(list);
/*     */     
/* 181 */     unemploymentPauseDTO.setAjc059(new Long((ajc097.intValue() - list.size() + 1)));
/* 182 */     System.out.println(unemploymentPauseDTO.getAjc059());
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
/* 207 */     List<UnemploymentProlongInfoDTO> list1 = new ArrayList<UnemploymentProlongInfoDTO>();
/*     */     
/* 209 */     CommonQueryBS query = new CommonQueryBS();
/* 210 */     query.setConnection(HBUtil.getHBSession().connection());
/* 211 */     StringBuffer sql = new StringBuffer("select a.eae007,a.eae008,a.eae009,b.eac064 from Jca3 a,Jca9 b where a.aaz308=b.aaz308 and a.aac001=" + aac001);
/* 212 */     query.setQuerySQL(sql.toString());
/* 213 */     Vector<?> vector = query.query();
/* 214 */     Iterator<?> iterator = vector.iterator();
/* 215 */     while (iterator.hasNext()) {
/* 216 */       HashMap tmp = (HashMap)iterator.next();
/* 217 */       UnemploymentProlongInfoDTO unemploymentProlongInfoDTO = new UnemploymentProlongInfoDTO();
/* 218 */       CopyIgnoreProperty.copyHashMap(tmp, unemploymentProlongInfoDTO);
/* 219 */       unemploymentProlongInfoDTO.setAac003(aac003);
/* 220 */       unemploymentProlongInfoDTO.setAae135(aae135);
/* 221 */       unemploymentProlongInfoDTO.setEjc001(ejc001);
/* 222 */       list1.add(unemploymentProlongInfoDTO);
/*     */     } 
/* 224 */     unemploymentPauseDTO.setList1(list1);
/*     */     
/* 226 */     return unemploymentPauseDTO;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 230 */     super.save();
/* 231 */     HBSession sess = HBUtil.getHBSession();
/* 232 */     Jca8 jca8 = new Jca8();
/* 233 */     CopyIgnoreProperty.copy(getBenefitChangeDTO(), jca8);
/* 234 */     if (getBenefitChangeDTO().getEjc007() != null && !getBenefitChangeDTO().getEjc007().equals("")) {
/* 235 */       jca8.setEjc007(DateUtil.parseDate(getBenefitChangeDTO().getEjc007()));
/*     */     }
/* 237 */     sess.save(jca8);
/*     */     
/* 239 */     Jca4 jca4 = new Jca4();
/* 240 */     Jca4Id id = new Jca4Id();
/* 241 */     id.setAaz308(getBenefitChangeDTO().getAaz308());
/* 242 */     id.setAac001(getBenefitChangeDTO().getAac001());
/* 243 */     jca4.setId(id);
/* 244 */     jca4.setAaz002(getBenefitChangeDTO().getAaz002());
/* 245 */     jca4.setAae002(getBenefitChangeDTO().getAae002());
/* 246 */     jca4.setAaz159(getBenefitChangeDTO().getAaz159());
/* 247 */     jca4.setEjc007((new SysCal()).getSysdate());
/* 248 */     jca4.setEjc008(new Long(1L));
/* 249 */     jca4.setAae013(getBenefitChangeDTO().getAae013());
/* 250 */     jca4.setAae100("1");
/* 251 */     jca4.setEjc016(getBenefitChangeDTO().getEac060().substring(4, 6));
/* 252 */     sess.save(jca4);
/*     */ 
/*     */     
/* 255 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateAae100(Long aac001) throws AppException {
/* 264 */     String query = new String();
/* 265 */     String ejc001 = new String();
/* 266 */     HBSession sess = HBUtil.getHBSession();
/* 267 */     query = "select  ejc001  from Jc10 where aac001 = :aac001 ";
/* 268 */     SQLQuery queryLastEjc001 = sess.createSQLQuery(query);
/* 269 */     queryLastEjc001.setLong("aac001", aac001.longValue());
/* 270 */     queryLastEjc001.addScalar("ejc001", (Type)Hibernate.STRING);
/* 271 */     ejc001 = (String)queryLastEjc001.uniqueResult();
/*     */     
/* 273 */     Query queryJc20 = HBUtil.getHBSession().createQuery("from Jc20 t where t.ejc001 = :ejc001");
/* 274 */     queryJc20.setString("ejc001", ejc001);
/*     */     
/* 276 */     if (queryJc20.list().isEmpty()) {
/* 277 */       throw new AppException("璇ュけ涓氫汉鍛樹俊鎭笉瀛樺湪锛?);
/*     */     }
/* 279 */     Jc20 Jc20Lst = queryJc20.list().get(0);
/* 280 */     Jc20Lst.setEjc005("1");
/* 281 */     sess.update(Jc20Lst);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\BenefitTerminateEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
