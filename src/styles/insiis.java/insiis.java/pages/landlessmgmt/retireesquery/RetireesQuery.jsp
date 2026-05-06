<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休综合查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<tags:BasicLandLessInfo/>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<odin:tab id="tab" width="98%" height="330">
   <odin:tabModel>
       <odin:tabItem title="基本信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="工资档案" id="tab2"></odin:tabItem>
       <odin:tabItem title="历史发放明细" id="tab3"></odin:tabItem>
       <odin:tabItem title="变动信息" id="tab4" isLast="true"></odin:tabItem>
  </odin:tabModel>
   <odin:tabCont itemIndex="tab1">
   <odin:groupBox title="业务信息">
   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0" >
   <tr>
     <odin:dateEdit property="AIC162" label="退休时间" required="false" disabled="true" width="105"/> 
     <odin:dateEdit property="BGDATE" label="待遇开始享受年月" required="false" disabled="true" width="105"/>  
     <odin:select property="AIC161" editor="true" data="['10', '离休'],['11', '红军离休'],['12', '抗战离休'],['13', '建国前老工人退休']" label="退休类别" required="false" disabled="true" size="15"/> 
   </tr>
   <tr>
     <odin:dateEdit property="EDDATE" label="待遇终止年月" required="false" disabled="true" width="105"/> 
     <odin:textEdit property="AAB0011" label="退休时单位编号" required="false" disabled="true" width="122"/> 
     <odin:select property="AAC014" editor="true" data="['1', '正高级技术职务'],['2', '副高级技术职务'],['3', '中级技术职务'],['4', '初级技术职务'],['5', '技术员'],['9', '其他']" label="民族" required="false" disabled="true" size="15"/>  
   </tr>
   <tr>
     <odin:select property="AAC011" editor="true" data="['11', '博士'],['12', '硕士'],['21', '大学'],['31', '大专'],['40', '中专'],['50', '技校'],['61', '高中'],['62', '职高'],['70', '初中'],['80', '小学'],['90', '文盲']" label="文化程度" required="false" disabled="true" size="15"/>
     <odin:dateEdit property="AAC007" label="参加工作日期" required="false" disabled="true" width="105"/>
     <odin:dateEdit property="EAC088" label="参加革命工作日期" required="false"  width="105"/>
   </tr>
   <tr> 
   <odin:textEdit property="RTYLJ" label="核定养老金" required="false" disabled="true" width="122" />
   <odin:textEdit property="LXZJE" label="离退休账户总金额" required="false" disabled="true" width="122"/>
   <odin:select property="AAE116" editor="true" data="['0', '正常发放'],['1', '待遇暂停'],['2', '待遇终止']" label="待遇发放状态" required="false" disabled="true" size="15"/>
   </tr>
   <tr> 
   <odin:select property="AAE145" editor="false" data="['1', '社保直接发放'],['2', '单位代发'],['3', '社会化发放（银行）'],['4', '邮政'],['5', '代理']" label="支付方式" required="false" disabled="true" size="15"/>
   <odin:select property="AAE008" editor="false" data="['1', '中国建设银行'],['2', '中国工商银行'],['3', '中国邮政'],['4', '中国农业银行']" label="银行行号" required="false" disabled="true" size="15"/>
   <odin:textEdit property="EAB021" label="银行账号" required="false" disabled="true" width="122"/>
   </tr>
   <tr>              
   <odin:textEdit property="AAE011" label="经办人" required="false" disabled="true" width="122"/>
   <odin:dateEdit property="AAE036" label="经办日期" required="false"  width="105"/> 
   <odin:select property="AAE147" editor="true" data="['1', '本统筹地区'],['2', '省内跨统筹地区'],['3', '军官正'],['4', '跨省(外省)']" label="缴费档次" required="false" disabled="true" size="15"/>
   </tr>
   <tr>
   <odin:select property="AAE146" editor="true" data="['1', '社区管理'],['2', '社保机构管理'],['3', '依托企业管理'],['9', '其他方式管理']" label="社会化管理方式" required="false" disabled="true" size="15"/>
   <odin:textEdit property="AAE007" label="邮政编码" required="false" disabled="true" width="122"/>
   </tr>
   <tr> 
    <odin:textEdit property="AAB016" label="联系人" required="false" disabled="true" width="122"/>
    <odin:textEdit property="AAE005" label="联系人电话" required="false" disabled="true" width="122"/>  
   </tr>



   <tr> 
   <odin:textEdit property="AAE006" label="联系地址" colspan="6" size="119" required="false" disabled="true"/>
   </tr>
  </table>
  </odin:groupBox>
   </odin:tabCont>     
   <odin:tabCont itemIndex="tab2">
      <table ><tr><td height="270" valign="top"><div id="gridDiv_grid2" ></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab3">
      <table><tr><td height="270" valign="top"><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont>  
      <odin:tabCont itemIndex="tab4">
      <table ><tr><td height="133" valign="top"><div id="gridDiv_grid4" ></div></td></tr>
     <tr><td height="135" valign="top"><div id="gridDiv_grid5"></div></td></tr></table>
   </odin:tabCont> 
</odin:tab>

<odin:grid property="grid2" applyTo="gridDiv_grid2" title="" width="750" height="270">
<odin:gridDataModel>
  <odin:gridDataCol name="AAD124" />
  <odin:gridDataCol name="EAE068" />
  <odin:gridDataCol name="AAE140"/>
  <odin:gridDataCol name="EAE069"/>
  <odin:gridDataCol name="EAE162"/>
  <odin:gridDataCol name="EAE072"/>
  <odin:gridDataCol name="AAE030"/>
  <odin:gridDataCol name="AAE042"/>
  <odin:gridDataCol name="AIC142" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="SALARY" header="支付项目编码"  dataIndex="AAD124" width="100" />
  <odin:gridColumn  header="支付项目名称" dataIndex="EAE068"width="100" />  
  <odin:gridColumn  header="险种类别" dataIndex="AAE140" width="100" />
  <odin:gridColumn  header="基金类型" dataIndex="EAE069" width="100" />
  <odin:gridColumn  header="支付类别" dataIndex="EAE162" width="100" />
  <odin:gridColumn  header="统筹类型" dataIndex="EAE072" width="100" />
  <odin:gridColumn  header="开始年月" dataIndex="AAE030" width="100" />
  <odin:gridColumn  header="终止年月" dataIndex="AAE042" width="100" />
  <odin:gridColumn  header="待遇金额" dataIndex="AIC142" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['011','退休养老金','养老','01','直接发放','固定','2007-1-1','2007-12-1','5000'],
        ['012','医疗费用报销','医保','02','直接发放','固定','2007-1-1','2007-12-1','5000']
</odin:griddata>		
</odin:grid>

<odin:grid property="grid3" applyTo="gridDiv_grid3" title="" width="750" height="270">
<odin:gridDataModel>
  <odin:gridDataCol name="AAE003" />
  <odin:gridDataCol name="EAE068" />
  <odin:gridDataCol name="AAE140"/>
  <odin:gridDataCol name="EAE069"/>
  <odin:gridDataCol name="EAE162"/>
  <odin:gridDataCol name="EAE072"/>
  <odin:gridDataCol name="AAE030"/>
  <odin:gridDataCol name="AAE042"/>
  <odin:gridDataCol name="AIC142" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="HISDETAL" header="应支付年月"  dataIndex="AAE003" width="90" />
  <odin:gridColumn  header="业务年月" dataIndex="EAE068"width="90" />  
  <odin:gridColumn  header="支付项目编码" dataIndex="AAE140" width="90" />
  <odin:gridColumn  header="支付项目名称" dataIndex="EAE069" width="90" />
  <odin:gridColumn  header="险种类别" dataIndex="EAE162" width="80" />
  <odin:gridColumn  header="基金类型" dataIndex="EAE072" width="80" />
  <odin:gridColumn  header="支付类别" dataIndex="AAE030" width="80" />
  <odin:gridColumn  header="统筹类型" dataIndex="AAE042" width="80" />
  <odin:gridColumn  header="支付方式" dataIndex="AAE042" width="80" />
  <odin:gridColumn  header="支付金额" dataIndex="AIC142" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
 ['2007-1-1','2007-1-15','001','工伤支付','05','01','直接发放','固定','邮政','2000'],
 ['2007-1-1','2007-1-15','001','医疗','05','01','直接发放','固定','邮政','1000']
</odin:griddata>		
</odin:grid>

<odin:grid property="grid6" applyTo="gridDiv_grid4" title="变动信息" width="750" height="105">
<odin:gridDataModel>
  <odin:gridDataCol name="AAE003" />
  <odin:gridDataCol name="EAE068" />
  <odin:gridDataCol name="AAE140"/>
  <odin:gridDataCol name="EAE069"/>
  <odin:gridDataCol name="EAE162"/>
  <odin:gridDataCol name="EAE072"/>
  <odin:gridDataCol name="AAE030"/>
  <odin:gridDataCol name="AIC142" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="UINFO" header="业务年月"  dataIndex="AAE003" width="90" />
  <odin:gridColumn  header="变动年月" dataIndex="EAE068"width="90" />  
  <odin:gridColumn  header="受理时间" dataIndex="AAE140" width="90" />
  <odin:gridColumn  header="变更类型" dataIndex="EAE069" width="90" />
  <odin:gridColumn  header="变动原因" dataIndex="EAE162" width="90" />
  <odin:gridColumn  header="参保标志" dataIndex="EAE072" width="90" />
  <odin:gridColumn  header="申报基数" dataIndex="AAE030" width="90" />
  <odin:gridColumn  header="人员状态" dataIndex="AIC142" width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['2007-1-1','2007-1-15','2007-2-15','职工中断','离职','在保','1300','在职'],
        ['2007-1-1','2007-1-15','2007-2-15','职工中断','退休死亡','退休','1300','终止']
</odin:griddata>		
</odin:grid>

<odin:grid property="grid7" applyTo="gridDiv_grid5" title="变动信息" width="750" height="108">
<odin:gridDataModel>
  <odin:gridDataCol name="AAE008" />
  <odin:gridDataCol name="AAE042"/>
  <odin:gridDataCol name="EAC021"/>
  <odin:gridDataCol name="EAB026"/>
  <odin:gridDataCol name="EAE032"/>
  <odin:gridDataCol name="AAE013"/>
  <odin:gridDataCol name="AAE011"/>
  <odin:gridDataCol name="AAE036" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="UINFO" header="委托机构"  dataIndex="AAE008" width="90" />
  <odin:gridColumn  header="医保类型" dataIndex="AAE042" width="90" />
  <odin:gridColumn  header="原参保状态" dataIndex="EAC021" width="90" />
  <odin:gridColumn  header="原单位" dataIndex="EAB026" width="90" />
  <odin:gridColumn  header="原委托机构" dataIndex="EAE032" width="90" />
  <odin:gridColumn  header="备注" dataIndex="AAE013" width="90" />
  <odin:gridColumn  header="经办人" dataIndex="AAE011" width="90" />
  <odin:gridColumn  header="经办日期" dataIndex="AAE036" width="90" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['地税','在保','在保','绍兴轻纺城','劳动局','托收','李四','2007-2-1'],
        ['地税','退休','在保','绍兴轻纺城','劳动局','托收','李四','2007-2-1']
</odin:griddata>		
</odin:grid>

<table border="0" id="myform" align="center" width="750" height="10" cellpadding="0" cellspacing="0">
   <br>
   <tr>
    <td width="430"></td>
    <td></td>
    <td width="70"><odin:button text="&nbsp刷    新&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp清    屏&nbsp" handler ="doSave" /></td>
    <td width="70"><odin:button text="&nbsp关    闭&nbsp" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

