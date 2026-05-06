/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.unemployment.bs.PrintCertificateDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc10;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc11;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca4;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jca8;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jcb1;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ import org.hibernate.type.Type;
/*     */ 
/*     */ public class PrintCertificateBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   PrintCertificateDTO dto;
/*     */   
/*     */   public PrintCertificateDTO getDto() {
/*  35 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(PrintCertificateDTO dto) {
/*  39 */     this.dto = dto;
/*     */   }
/*     */   
/*     */   public PrintCertificateDTO findperson(Long aac001) throws AppException {
/*  43 */     PrintCertificateDTO dto = new PrintCertificateDTO();
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     SysCal syscal = new SysCal();
/*  46 */     Query queryAc60 = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('50')");
/*  47 */     queryAc60.setLong("aac001", aac001.longValue());
/*  48 */     List<Ac60> Ac60Lst = queryAc60.list();
/*     */     
/*  50 */     if (Ac60Lst.isEmpty())
/*  51 */       throw new AppException("璇ヤ汉鍛樹笉浜彈澶变笟寰呴亣锛?); 
/*  52 */     if (!((Ac60)Ac60Lst.get(0)).getAae116().equals("2")) {
/*  53 */       throw new AppException("璇ヤ汉鍛樹笉澶勪簬缁堟鐘舵€侊紝璇峰厛缁堟锛?);
/*     */     }
/*     */     
/*  56 */     dto.setEae007(((Ac60)Ac60Lst.get(0)).getEae007());
/*  57 */     dto.setEae008(((Ac60)Ac60Lst.get(0)).getEae008());
/*  58 */     Long eae007 = ((Ac60)Ac60Lst.get(0)).getEae007();
/*  59 */     Long eae008 = ((Ac60)Ac60Lst.get(0)).getEae008();
/*     */ 
/*     */     
/*  62 */     int eac061 = DateUtil.addMonths(DateUtil.getYM(HBUtil.getSysdate()).intValue(), 1);
/*     */ 
/*     */     
/*  65 */     Query queryJc10 = HBUtil.getHBSession().createQuery("from Jc10 where aac001=:aac001");
/*  66 */     queryJc10.setLong("aac001", aac001.longValue());
/*  67 */     List<Jc10> Jc10Lst = queryJc10.list();
/*     */     
/*  69 */     if (Jc10Lst.isEmpty()) {
/*  70 */       throw new AppException("鏃犺浜哄憳鐨勫け涓氭。妗堬紒");
/*     */     }
/*  72 */     dto.setEab036(((Jc10)Jc10Lst.get(0)).getEab036());
/*  73 */     dto.setAjc097(((Jc10)Jc10Lst.get(0)).getAjc097());
/*  74 */     dto.setEjc001(((Jc10)Jc10Lst.get(0)).getEjc001());
/*     */     
/*  76 */     Query queryAcd7 = HBUtil.getHBSession().createQuery(" from Acd7 t  where   t.aac001=:aac001 and t.eae003 in ('50') and t.aae002= ( select max(a.aae002) from Acd7 a  where a.aac001=:aac001  and a.eae003 in ('50') )");
/*  77 */     queryAcd7.setLong("aac001", aac001.longValue());
/*  78 */     List<Acd7> Acd7Lst = queryAcd7.list();
/*  79 */     if (!Acd7Lst.isEmpty()) {
/*  80 */       dto.setFlag("1");
/*     */ 
/*     */       
/*  83 */       Query queryAc20 = HBUtil.getHBSession().createQuery(" from Ac20 t  where   t.aac001=:aac001  and  t.aae140='50' ");
/*  84 */       queryAc20.setLong("aac001", ((Acd7)Acd7Lst.get(0)).getAac001().longValue());
/*  85 */       List<Ac20> Ac20Lst = queryAc20.list();
/*  86 */       if (Ac20Lst.isEmpty()) {
/*  87 */         throw new AppException("鏃犲弬淇濆崟浣嶄俊鎭紒");
/*     */       }
/*     */       
/*  90 */       Query queryAe10 = HBUtil.getHBSession().createQuery(" from Ae10 t  where   t.aaz001=:aaz001  ");
/*  91 */       queryAe10.setLong("aaz001", ((Ac20)Ac20Lst.get(0)).getAaz001().longValue());
/*  92 */       List<Ae10> Ae10Lst = queryAe10.list();
/*  93 */       if (Ae10Lst.isEmpty()) {
/*  94 */         throw new AppException("鏃犺鍗曚綅淇℃伅锛?);
/*     */       }
/*     */       
/*  97 */       dto.setAab004(((Ae10)Ae10Lst.get(0)).getAab004());
/*  98 */       Query queryJcb1 = HBUtil.getHBSession().createQuery("from Jcb1 a where a.aac001=:aac001 and a.aae002>=" + eae007 + 
/*  99 */           " and a.aae002<=" + eae008 + " order by a.aae002");
/* 100 */       queryJcb1.setLong("aac001", aac001.longValue());
/* 101 */       List<Jcb1> Jcb1List = queryJcb1.list();
/*     */       
/* 103 */       Query queryJca4 = HBUtil.getHBSession().createQuery("from Jca4 a where a.id.aac001=:aac001 and a.aae002>=" + eae007 + 
/* 104 */           " and a.aae002<=" + eae008 + " order by a.aae002");
/* 105 */       queryJca4.setLong("aac001", aac001.longValue());
/* 106 */       List<Jca4> Jca4List = queryJca4.list();
/*     */       
/* 108 */       int aa = 0;
/* 109 */       if (Jca4List.isEmpty()) {
/* 110 */         for (Jcb1 jcb1 : Jcb1List) {
/* 111 */           aa++;
/*     */         }
/*     */       } else {
/* 114 */         for (Jcb1 jcb1 : Jcb1List) {
/* 115 */           int X = jcb1.getAae002().intValue();
/* 116 */           int flag = 0;
/* 117 */           for (Jca4 Jca4 : Jca4List) {
/* 118 */             if (X == Jca4.getAae002().intValue()) {
/* 119 */               flag = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 123 */           if (flag == 0) {
/* 124 */             aa++;
/*     */           }
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 131 */       dto.setAjc059(new Long((((Jc10)Jc10Lst.get(0)).getAjc097().intValue() - aa)));
/*     */       
/* 133 */       dto.setAaa222(String.valueOf(aa));
/*     */     }
/* 135 */     else if (((Ac60)Ac60Lst.get(0)).getEae007().longValue() == eac061 && Acd7Lst.isEmpty()) {
/* 136 */       dto.setFlag("2");
/* 137 */       dto.setAaa222("0");
/* 138 */       dto.setAjc059(((Jc10)Jc10Lst.get(0)).getAjc097());
/*     */       
/* 140 */       Query queryJca8 = HBUtil.getHBSession().createQuery(" from Jca8 t  where  t.aac001=锛歛ac001 and t.aae002= (select max(a.aae002) from Jca8 a  and a.aac001=:aac001)");
/* 141 */       queryJca8.setLong("aac001", aac001.longValue());
/* 142 */       List<Jca8> Jca8Lst = queryJca8.list();
/* 143 */       if (Jca8Lst.isEmpty()) {
/* 144 */         throw new AppException("鏃犺浜哄憳鐨勫仠姝㈡。妗堬紒");
/*     */       }
/* 146 */       dto.setAab004(((Jca8)Jca8Lst.get(0)).getAab004());
/*     */     
/*     */     }
/* 149 */     else if (Acd7Lst.isEmpty()) {
/* 150 */       dto.setFlag("3");
/* 151 */       Query queryJcb1 = HBUtil.getHBSession().createQuery("from Jcb1 a where a.aac001=:aac001 and a.aae002>=" + eae007 + 
/* 152 */           " and a.aae002<=" + eae008 + " order by a.aae002");
/* 153 */       queryJcb1.setLong("aac001", aac001.longValue());
/* 154 */       List<Jcb1> Jcb1List = queryJcb1.list();
/*     */       
/* 156 */       Query queryJca4 = HBUtil.getHBSession().createQuery("from Jca4 a where a.id.aac001=:aac001 and a.aae002>=" + eae007 + 
/* 157 */           " and a.aae002<=" + eae008 + " order by a.aae002");
/* 158 */       queryJca4.setLong("aac001", aac001.longValue());
/* 159 */       List<Jca4> Jca4List = queryJca4.list();
/*     */       
/* 161 */       int aa = 0;
/* 162 */       if (Jca4List.isEmpty()) {
/* 163 */         for (Jcb1 jcb1 : Jcb1List) {
/* 164 */           aa++;
/*     */         }
/*     */       } else {
/* 167 */         for (Jcb1 jcb1 : Jcb1List) {
/* 168 */           int X = jcb1.getAae002().intValue();
/* 169 */           int flag = 0;
/* 170 */           for (Jca4 Jca4 : Jca4List) {
/* 171 */             if (X == Jca4.getAae002().intValue()) {
/* 172 */               flag = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 176 */           if (flag == 0) {
/* 177 */             aa++; continue;
/* 178 */           }  if (flag == 1) {
/* 179 */             aa--;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 184 */       dto.setAjc059(new Long((((Jc10)Jc10Lst.get(0)).getAjc097().intValue() - aa + 1)));
/*     */       
/* 186 */       dto.setAaa222(String.valueOf(aa));
/*     */ 
/*     */       
/* 189 */       Query queryJca8 = HBUtil.getHBSession().createQuery(" from Jca8 t  where  t.aac001=:aac001 and t.aae002= (select max(a.aae002) from Jca8 a  where  a.aac001=:aac001)");
/* 190 */       queryJca8.setLong("aac001", aac001.longValue());
/* 191 */       List<Jca8> Jca8Lst = queryJca8.list();
/* 192 */       if (Jca8Lst.isEmpty()) {
/* 193 */         throw new AppException("鏃犺浜哄憳鐨勫仠姝㈡。妗堬紒");
/*     */       }
/* 195 */       dto.setAab004(((Jca8)Jca8Lst.get(0)).getAab004());
/*     */     } 
/*     */ 
/*     */     
/* 199 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public PrintCertificateDTO findaac003Succ(Long aac001) throws AppException {
/* 204 */     PrintCertificateDTO dto = new PrintCertificateDTO();
/* 205 */     HBSession sess = HBUtil.getHBSession();
/* 206 */     Query queryAc01 = HBUtil.getHBSession().createQuery("from Ac01 where aac001=:aac001");
/* 207 */     queryAc01.setLong("aac001", aac001.longValue());
/* 208 */     List<Ac01> Ac01Lst = queryAc01.list();
/*     */     
/* 210 */     if (Ac01Lst.isEmpty()) {
/* 211 */       throw new AppException("鏃犺浜哄憳鐨勪俊鎭紒");
/*     */     }
/*     */     
/* 214 */     dto.setAac003(((Ac01)Ac01Lst.get(0)).getAac003());
/* 215 */     dto.setAac004(((Ac01)Ac01Lst.get(0)).getAac004());
/*     */     
/* 217 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 232 */     HBSession sess = HBUtil.getHBSession();
/* 233 */     this.dto.setEjc011(getEjc111(this.dto.getAac001_1()));
/* 234 */     Jc11 jc11 = new Jc11();
/* 235 */     BeanUtil.propertyCopy(this.dto, jc11);
/* 236 */     jc11.setAac001(this.dto.getAac001_1());
/* 237 */     jc11.setEjc111(this.dto.getEjc011());
/* 238 */     sess.save(jc11);
/* 239 */     sess.flush();
/* 240 */     return null;
/*     */   }
/*     */   
/*     */   private String getEjc111(Long aac001) throws AppException {
/* 244 */     String ejc111 = new String();
/* 245 */     String date = new String();
/* 246 */     SysCal syscal = new SysCal();
/* 247 */     String query = new String();
/* 248 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 250 */     query = "select nvl(max(ejc111),1) ejc111 from Jc11 where ejc111 like 'D" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "%'";
/* 251 */     SQLQuery queryLastEjc111 = sess.createSQLQuery(query);
/* 252 */     queryLastEjc111.addScalar("ejc111", (Type)Hibernate.STRING);
/* 253 */     ejc111 = (String)queryLastEjc111.uniqueResult();
/*     */     
/* 255 */     if (ejc111.equals("1")) {
/* 256 */       return "D" + DateUtil.getYM(syscal.getSysdate()).toString().substring(0, 4) + "0001";
/*     */     }
/* 258 */     long next = Long.parseLong(ejc111.substring(1, 9));
/* 259 */     next++;
/* 260 */     return "D" + next;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\PrintCertificateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
