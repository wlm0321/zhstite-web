<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>大病保险拨付明细（中心报销）</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<body>
<odin:base>
<script type="text/javascript" src="illInsuranceAppDtNetSetsg.js"></script>
 <odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<table width="98%">
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			   <odin:dateEdit property="tjkssj" label="统计开始时间" onkeydown="doTab(this)" onblur="doTime(this)"></odin:dateEdit>
			   <odin:dateEdit property="tjjssj" label="统计结束时间" onkeydown="doTab(this)" onblur="doTime(this)"></odin:dateEdit>
			   <td><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>	   	
			   </tr>
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<odin:gridSelectColJs name="xb" codeType="AAC004"></odin:gridSelectColJs>
     	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				       
		</odin:toolBar>
	<odin:editgrid property="grid1"   topBarId="myToolBar1"    bbarId="pagetoolbar"   title="明细信息"   width="768" height="350"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
  <odin:gridJsonDataModel>
  <odin:gridDataCol name="tfbj" />
  <odin:gridDataCol name="jbyf" />
  <odin:gridDataCol name="sbjgbm" />
  <odin:gridDataCol name="sbddyljgbm" />
  <odin:gridDataCol name="ddyljgmc" />
  <odin:gridDataCol name="yljgjsdj" />
  <odin:gridDataCol name="yljgdylb" />
  <odin:gridDataCol name="mzzylsh" />
  <odin:gridDataCol name="sbbh" />
  <odin:gridDataCol name="ybkh" />
  <odin:gridDataCol name="xm" />
  <odin:gridDataCol name="xb" />
  <odin:gridDataCol name="cblx" />
  <odin:gridDataCol name="rylb" />
  <odin:gridDataCol name="zjlx" />
  <odin:gridDataCol name="zjhm" />
  <odin:gridDataCol name="jylx" />
  <odin:gridDataCol name="ghdjsj" />
  <odin:gridDataCol name="sbjbbm" />
  <odin:gridDataCol name="sbcyzd" />
  <odin:gridDataCol name="ksmc" />
  <odin:gridDataCol name="zwlx" />
  <odin:gridDataCol name="mzjzyy" />
  <odin:gridDataCol name="zyyy" />
  <odin:gridDataCol name="ryrq" />
  <odin:gridDataCol name="cyrq" />
  <odin:gridDataCol name="jsrq" />
  <odin:gridDataCol name="jsjz" />
  <odin:gridDataCol name="jyms" />
  <odin:gridDataCol name="djh" />
  <odin:gridDataCol name="ddsx" />
  <odin:gridDataCol name="qyfw" />
  <odin:gridDataCol name="pkzfdx" />
  <odin:gridDataCol name="bcyyfyfsje" />
  <odin:gridDataCol name="jbylkbxfy" />
  <odin:gridDataCol name="dsfbzfy" />
  <odin:gridDataCol name="zlfy" />
  <odin:gridDataCol name="zwzlje" />
  <odin:gridDataCol name="zffy" />
  <odin:gridDataCol name="bcjbylqfxje" />
  <odin:gridDataCol name="jbylzffy" />
  <odin:gridDataCol name="dsfbzfy" />
  <odin:gridDataCol name="qtbxje" />
  <odin:gridDataCol name="bcdbkbxfy" />
  <odin:gridDataCol name="bcdbpffy" />
  <odin:gridDataCol name="jslx" />
  <odin:gridDataCol name="bdsjzr" />
  <odin:gridDataCol name="ypf" />
  <odin:gridDataCol name="clf" />
  <odin:gridDataCol name="zlf" />
  <odin:gridDataCol name="fwssf" />
  <odin:gridDataCol name="yh" />
  <odin:gridDataCol name="mc" />
  <odin:gridDataCol name="zh" />
  <odin:gridDataCol name="yf"/>
  <odin:gridDataCol name="hjbdbzf" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	 <odin:gridColumn  header="退费标记" dataIndex="tfbj"  edited="true" editor="text"  width="70"  />
	 <odin:gridColumn  header="结报月份" dataIndex="jbyf"  edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="社保机构编码" dataIndex="sbjgbm"  edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="社保定点医疗机构编码" dataIndex="sbddyljgbm" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="定点医疗机构名称" dataIndex="ddyljgmc"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="医疗机构技术等级" dataIndex="yljgjsdj"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="医疗机构待遇类别" dataIndex="yljgdylb"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="门诊/住院流水号" dataIndex="mzzylsh"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="社保编号" dataIndex="sbbh"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="医保卡号" dataIndex="ybkh"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="姓名" dataIndex="xm"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="性别" dataIndex="xb"   codeType="aac004" editor="select"    width="40"    />
     <odin:gridColumn  header="参保类型" dataIndex="cblx" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="人员类别" dataIndex="rylb" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="证件类型" dataIndex="zjlx" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="证件号码" dataIndex="zjhm" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="就医类型" dataIndex="jylx" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="挂号/登记时间" dataIndex="ghdjsj" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="社保疾病编码" dataIndex="sbjbbm" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="社保出院诊断" dataIndex="sbcyzd" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="科室名称" dataIndex="ksmc" edited="true" editor="text"  width="70" />
     <odin:gridColumn  header="转外类型" dataIndex="zwlx"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="门诊就诊原因" dataIndex="mzjzyy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="住院原因" dataIndex="zyyy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="入院日期" dataIndex="ryrq"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="出院日期" dataIndex="cyrq"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="结算日期" dataIndex="jsrq"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="结算基准" dataIndex="jsjz"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="就医模式" dataIndex="jyms"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="单据号" dataIndex="djh"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="定点属性" dataIndex="ddsx"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="区域范围" dataIndex="qyfw"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="赔款支付对象" dataIndex="pkzfdx"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="本次医疗费用发生金额" dataIndex="bcyyfyfsje"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="基本医疗可报销费用" dataIndex="jbylkbxfy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="自理费用" dataIndex="zlfy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="转外自理金额" dataIndex="zwzlje"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="自费费用" dataIndex="zffy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="本次基本医疗起付线金额" dataIndex="bcjbylqfxje"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="基本医疗支付费用" dataIndex="jbylzffy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="第三方补助费用" dataIndex="dsfbzfy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="其他报销金额" dataIndex="qtbxje"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="本次大病可报销费用" dataIndex="bcdbkbxfy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="本次大病赔付费用" dataIndex="bcdbpffy"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="结算类型" dataIndex="jslx"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="保单三级责任" dataIndex="bdsjzr"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="药品费" dataIndex="ypf"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="材料费" dataIndex="clf"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="诊疗费" dataIndex="zlf"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="服务设施费" dataIndex="fwssf"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="银行" dataIndex="yh"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="名称" dataIndex="mc"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="账号" dataIndex="zh"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="月份" dataIndex="yf"   edited="true" editor="text"  width="70"  />
     <odin:gridColumn  header="罕见病大病支付" dataIndex="hjbdbzf"   edited="true" editor="text"  width="70" isLast="true"  />
</odin:gridColumnModel>
<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>			
</odin:editgrid>
 
<script>
 
</script>
</odin:base>
</body>
</html>

