/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.StatAccountMaintainDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class StatAccountMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<StatAccountMaintainDTO> getAccountInfo(Long aac001) throws AppException {
/*  30 */     HBSession session = HBUtil.getHBSession();
/*  31 */     Query ac02Query = session.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008=:aac008");
/*  32 */     ac02Query.setLong("aac001", aac001.longValue());
/*  33 */     ac02Query.setString("aae140", "10");
/*  34 */     ac02Query.setString("aac008", "1");
/*  35 */     List<Ac02> ac02List = ac02Query.list();
/*  36 */     if (ac02List.size() <= 0) {
/*  37 */       throw new AppException("璇ヤ汉鍛樿繕鏈弬淇?);
/*     */     }
/*  39 */     Query ic02Query = session.createQuery("from Ic02 a where a.aaz159=:aaz159 and a.aae001 in (1996,1997)");
/*  40 */     ic02Query.setLong("aaz159", ((Ac02)ac02List.get(0)).getAaz159().longValue());
/*  41 */     List<Ic02> ic02List = ic02Query.list();
/*  42 */     if (ic02List.size() <= 0) {
/*  43 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪甯愭埛淇℃伅闇€瑕佸鍔?);
/*     */     }
/*  45 */     List<StatAccountMaintainDTO> dtoList = new ArrayList<StatAccountMaintainDTO>();
/*  46 */     for (int i = 0; i < ic02List.size(); i++) {
/*  47 */       StatAccountMaintainDTO dto = new StatAccountMaintainDTO();
/*  48 */       CopyIgnoreProperty.copy(ic02List.get(i), dto);
/*  49 */       dtoList.add(dto);
/*     */     } 
/*  51 */     return dtoList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(StatAccountMaintainDTO dto) throws AppException {
/*  58 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  60 */     if (dto.getAaz117().longValue() == 0L) {
/*  61 */       Query ac02Query = session.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008=:aac008");
/*  62 */       ac02Query.setLong("aac001", dto.getAac001().longValue());
/*  63 */       ac02Query.setString("aae140", "10");
/*  64 */       ac02Query.setString("aac008", "1");
/*  65 */       List<Ac02> ac02List = ac02Query.list();
/*  66 */       if (ac02List.size() <= 0) {
/*  67 */         throw new AppException("璇ヤ汉鍛樿繕鏈弬淇?);
/*     */       }
/*  69 */       dto.setAaz159(((Ac02)ac02List.get(0)).getAaz159());
/*  70 */       dto.setAae253(Double.valueOf(0.0D));
/*  71 */       dto.setAae256(Double.valueOf(0.0D));
/*  72 */       dto.setEac006(Double.valueOf(0.0D));
/*  73 */       dto.setAae254(Double.valueOf(0.0D));
/*  74 */       dto.setAae257(Double.valueOf(0.0D));
/*  75 */       dto.setEac007(Double.valueOf(0.0D));
/*  76 */       dto.setAic042(Long.valueOf(0L));
/*  77 */       dto.setAae259(Double.valueOf(0.0D));
/*  78 */       dto.setEac008(Double.valueOf(0.0D));
/*  79 */       dto.setAae260(Double.valueOf(0.0D));
/*  80 */       dto.setEac009(Double.valueOf(0.0D));
/*  81 */       dto.setAae262(Double.valueOf(0.0D));
/*  82 */       dto.setAae263(Double.valueOf(0.0D));
/*  83 */       dto.setEac010(Double.valueOf(0.0D));
/*  84 */       dto.setAae264(Double.valueOf(0.0D));
/*  85 */       dto.setAae265(Double.valueOf(0.0D));
/*  86 */       dto.setEac011(Double.valueOf(0.0D));
/*  87 */       dto.setEac013(Long.valueOf(0L));
/*  88 */       dto.setEac012(Double.valueOf(0.0D));
/*  89 */       dto.setEac033(Double.valueOf(0.0D));
/*  90 */       dto.setEac034(Double.valueOf(0.0D));
/*  91 */       dto.setEac035(Double.valueOf(0.0D));
/*  92 */       dto.setEac017(Double.valueOf(0.0D));
/*  93 */       dto.setEac018(Double.valueOf(0.0D));
/*  94 */       dto.setEac019(Double.valueOf(0.0D));
/*  95 */       dto.setEac020(Long.valueOf(0L));
/*  96 */       dto.setEac021(Double.valueOf(0.0D));
/*  97 */       dto.setEac023(Double.valueOf(0.0D));
/*  98 */       dto.setEac025(Double.valueOf(0.0D));
/*  99 */       dto.setEac022(Double.valueOf(0.0D));
/* 100 */       dto.setEac024(Double.valueOf(0.0D));
/* 101 */       dto.setEac026(Double.valueOf(0.0D));
/* 102 */       dto.setEac058(Long.valueOf(0L));
/* 103 */       dto.setEac027(Double.valueOf(0.0D));
/* 104 */       dto.setEac029(Double.valueOf(0.0D));
/* 105 */       dto.setEac031(Double.valueOf(0.0D));
/* 106 */       dto.setEac028(Double.valueOf(0.0D));
/* 107 */       dto.setEac030(Double.valueOf(0.0D));
/* 108 */       dto.setEac032(Double.valueOf(0.0D));
/* 109 */       dto.setEia001(Double.valueOf(0.0D));
/* 110 */       dto.setEaa003(Double.valueOf(0.0D));
/* 111 */       dto.setEic001(Double.valueOf(0.0D));
/* 112 */       dto.setEic002(Double.valueOf(0.0D));
/* 113 */       dto.setEic003(Double.valueOf(0.0D));
/* 114 */       dto.setEac036(Long.valueOf(0L));
/* 115 */       dto.setEac037(Double.valueOf(0.0D));
/* 116 */       dto.setEac040("0");
/* 117 */       dto.setEac041("0");
/* 118 */       dto.setAaz117(Long.valueOf(HBUtil.getSequence("SQ_AAZ117")));
/* 119 */       Ic02 ic02in = new Ic02();
/* 120 */       BeanUtil.propertyCopy(dto, ic02in);
/* 121 */       session.save(ic02in);
/*     */     }
/*     */     else {
/*     */       
/* 125 */       Query ic02Query = HBUtil.getHBSession().createQuery("from Ic02 a where a.aaz117=:aaz117");
/* 126 */       ic02Query.setLong("aaz117", dto.getAaz117().longValue());
/* 127 */       List<Ic02> ic02List = ic02Query.list();
/* 128 */       Ic02 ic02update = ic02List.get(0);
/* 129 */       BeanUtil.propertyCopy(dto, ic02update);
/* 130 */       HBUtil.getHBSession().update(ic02update);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\StatAccountMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
