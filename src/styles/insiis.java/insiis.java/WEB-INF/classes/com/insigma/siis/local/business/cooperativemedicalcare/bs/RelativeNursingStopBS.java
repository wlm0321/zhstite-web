/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.Jcxx;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac75;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac76;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingStop.RelativeNursingStopDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RelativeNursingStopBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Acd1 acd1;
/*     */   private Acd2 acd2;
/*     */   private Ac75 ac75;
/*     */   private Ac75 ac75_old;
/*     */   Ac76 ac76;
/*     */   
/*     */   public void checkdy(Long aac001) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     List<Ac75> ac75list = sess.createQuery("from Ac75 where aac001=" + aac001 + " and aae100='1' " + 
/*  54 */         "and aae016='1' ").list();
/*  55 */     if (ac75list.size() < 1)
/*  56 */       throw new AppException("璇ヤ汉鍛樻湭鍔炵悊杩戜翰灞炴姢鐞嗗緟閬?); 
/*  57 */     if (ac75list.size() > 1) {
/*  58 */       throw new AppException("璇ヤ汉鍛樻湁澶氭潯閲嶅淇℃伅锛岃鑱旂郴绠＄悊鍛?);
/*     */     }
/*     */   }
/*     */   
/*     */   public Ac75 getdy(Long aac001) throws AppException {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     List<Ac75> ac75list = sess.createQuery("from Ac75 a where a.aac001=" + aac001 + " " + 
/*  65 */         " and a.aae100='1' and a.aae016='1' ")
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  70 */       .list();
/*  71 */     return ac75list.get(0);
/*     */   }
/*     */   public List<Jcxx> getXx(String aae135) {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     SQLQuery query = sess.createSQLQuery("select a.aac003,a.aae135,a.aac001,b.aae008,b.aae010,b.aae009,b.eaz049  from ac01 a,kc54 b where a.aac001=b.aac001(+) and b.eaz050(+)='1' and b.aae100(+)='1' And a.aae135='" + 
/*     */         
/*  77 */         aae135 + "'");
/*  78 */     List<Jcxx> corps = new ArrayList<Jcxx>();
/*  79 */     Iterator<?> iterator = query.list().iterator();
/*  80 */     while (iterator.hasNext()) {
/*  81 */       Object[] obj = (Object[])iterator.next();
/*  82 */       Jcxx corp = new Jcxx();
/*  83 */       if (obj[0] != null)
/*  84 */         corp.setAac003(obj[0].toString()); 
/*  85 */       if (obj[1] != null)
/*  86 */         corp.setAae135(obj[1].toString()); 
/*  87 */       if (obj[2] != null)
/*  88 */         corp.setAac001(obj[2].toString()); 
/*  89 */       if (obj[3] != null)
/*  90 */         corp.setAae008(obj[3].toString()); 
/*  91 */       if (obj[4] != null)
/*  92 */         corp.setAae010(obj[4].toString()); 
/*  93 */       if (obj[5] != null)
/*  94 */         corp.setAae009(obj[5].toString()); 
/*  95 */       if (obj[6] != null)
/*  96 */         corp.setEaz049(obj[6].toString()); 
/*  97 */       corps.add(corp);
/*     */     } 
/*  99 */     return corps;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(RelativeNursingStopDTO dto) throws AppException {
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     Ac75 ac75 = (Ac75)sess.createQuery("from Ac75 where aac001=" + dto.getAac001() + " and aae100='1' " + 
/* 106 */         "and aae016='1' ").uniqueResult();
/* 107 */     Ac75 ac75_new = new Ac75();
/* 108 */     BeanUtil.propertyCopy(ac75, ac75_new);
/* 109 */     BeanUtil.propertyCopy(dto, ac75_new);
/* 110 */     ac75_new.setAae016("0");
/* 111 */     ac75_new.setEnc013(dto.getEac061());
/* 112 */     sess.save(ac75_new);
/* 113 */     SysCal syscal = new SysCal();
/* 114 */     Ac76 ac76 = new Ac76();
/* 115 */     BeanUtil.propertyCopy(dto, ac76);
/* 116 */     ac76.setAae002(syscal.getPyym());
/* 117 */     ac76.setAaz159(ac75.getAaz159());
/* 118 */     ac76.setEae003("27");
/* 119 */     ac76.setEac059("2703");
/* 120 */     sess.save(ac76);
/* 121 */     ac76.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 122 */     ac76.setAae036(new Date());
/* 123 */     ac76.setAae016("0");
/* 124 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     this.acd1 = (Acd1)sess.createQuery("from Acd1 where aaz308=" + aaz308).uniqueResult();
/* 131 */     this.acd2 = (Acd2)sess.createQuery("from Acd2 where aaz308=" + aaz308).uniqueResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     this.ac76 = (Ac76)sess.get(Ac76.class, aaz308);
/* 138 */     this.ac75 = (Ac75)sess.createQuery("from Ac75 where aaz308=" + aaz308).uniqueResult();
/* 139 */     this.ac75_old = 
/* 140 */       (Ac75)sess.createQuery("from Ac75 where aac001=" + this.ac75.getAac001() + " and aae100='1' and aae016='1'").uniqueResult();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     SysCal syscal = new SysCal();
/* 148 */     Long eaz047 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ047")));
/* 149 */     Ac82 ac82 = new Ac82();
/* 150 */     Long eaz070 = null;
/* 151 */     Long eaz035 = null;
/* 152 */     eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 153 */     eaz035 = Long.valueOf(0L);
/* 154 */     if (this.acd1 != null) {
/* 155 */       BeanUtil.propertyCopy(this.acd1, ac82);
/* 156 */       ac82.setEaz070(eaz070);
/* 157 */       ac82.setEaz035(eaz035);
/* 158 */       ac82.setEaz047(eaz047);
/* 159 */       ac82.setEae014("1");
/* 160 */       ac82.setEic013(Double.valueOf(0.0D));
/* 161 */       ac82.setAae002(syscal.getPyym());
/* 162 */       Ac83 ac83 = new Ac83();
/* 163 */       BeanUtil.propertyCopy(this.acd2, ac83);
/* 164 */       ac83.setEaz047(eaz047);
/* 165 */       ac83.setAaa036(this.acd2.getId().getAaa036());
/* 166 */       ac83.setEaz048(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ048"))));
/* 167 */       ac83.setEac064(this.acd2.getAae041());
/* 168 */       ac83.setAae019(this.acd2.getEac063());
/* 169 */       sess.save(ac82);
/* 170 */       sess.save(ac83);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit1() throws AppException {
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     this.ac75.setAae016("1");
/* 178 */     this.ac75.setAae015(new Date());
/* 179 */     this.ac75.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 180 */     this.ac75_old.setAae100("0");
/* 181 */     sess.update(this.ac75);
/* 182 */     sess.update(this.ac75_old);
/* 183 */     this.ac76.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 184 */     this.ac76.setAae015(new Date());
/* 185 */     this.ac76.setAae016("1");
/* 186 */     sess.update(this.ac76);
/* 187 */     Ac60 ac60 = new Ac60();
/* 188 */     List<Ac60> ac60list = sess.createQuery("from Ac60 where aac001=" + this.ac76.getAac001() + " and eae003 ='27' and " + 
/* 189 */         " aae116 in ('0') and to_char(sysdate,'yyyymm') between eae007 and nvl(eae008,209912)").list();
/* 190 */     if (ac60list.size() == 1)
/* 191 */     { ac60 = ac60list.get(0); }
/* 192 */     else { if (ac60list.size() > 0) {
/* 193 */         throw new AppException("璇ヤ汉鍛樿繎浜插睘鎶ょ悊寰呴亣澶氭潯");
/*     */       }
/* 195 */       throw new AppException("璇ヤ汉鍛樻湭浜彈杩戜翰灞炴姢鐞嗗緟閬?); }
/*     */     
/* 197 */     ac60.setEae008(this.ac76.getEac061());
/* 198 */     ac60.setAae116("2");
/* 199 */     sess.update(ac60);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\RelativeNursingStopBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
