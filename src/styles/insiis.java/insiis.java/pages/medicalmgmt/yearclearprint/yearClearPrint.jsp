<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>年度清算拨付单打印</title>
<odin:head />
</head>

<body>
<odin:base>

<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="yearClearPrint.js"></script>
<script type="text/javascript" src="divideIntoGroupsByAaz107Stub.js"></script>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

 <odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="全部定点机构打印(<U>U</U>)"  handler="allprintnew" iconCls="iconToolBarBtnSave"/>
	<odin:separator />	
	<odin:buttonForToolBar  text="批量打印(<U>P</U>)"  handler="doSaveallnew" iconCls="iconToolBarBtnSave"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="打印(<U>S</U>)"  handler="doSavenew" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		       
       <odin:dateEdit property="ake056_bg" label="年度清算经办开始日期" size="15"  onkeydown="doTab(this)" onblur="doTime(this)" />
       <odin:dateEdit property="ake056_ed" label="年度清算经办结束日期" size="15"   onkeydown="doTab(this)" onblur="doAae031(this)" />		
	  <odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="28" label="定点机构">		   
  		 	 </odin:select>	
  		 	 <td colspan="3"><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	  <odin:hidden property="akb020" /> 
	 <odin:hidden property="aaz107" />
	  
   </tr>
   <tr>	
   <odin:select property="eae020" label="险种"  data="['20','职工医保'],['27','老办法'],['25','居民医保'],['100','全部']" value='20'   size="15">  </odin:select>
   <td colspan="2">
   <table>
 	  <odin:textEdit property="bfny" label="拨付时间" maxlength="8" size="10"></odin:textEdit>  
 	  <odin:textEdit property="bfny2" label="—" maxlength="8" size="10"></odin:textEdit>  
	</table>
	</td>
		<odin:select property="ekf004" codeType="ekf004" label="管理员" disabled="false"  size="15"   ></odin:select>  
	<td width="60" align="right">
	</tr>
	<tr>	
		<odin:textEdit  label="经办人"  property="aae011" size="15"  ></odin:textEdit> 
   		<odin:select property="djl001" label="单据联" onchange=""  data="['1','业务联'],['2','定点机构联']" size="15">  </odin:select>
   	 	<td  align="right" colspan="4"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
   </tr>
   <tr>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
 
<odin:gridSelectColJs name="aka028" codeType="aka028"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aae016" codeType="EAZ002"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka018" codeType="aka018"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae0201"/>
<odin:toolBar property="myToolBar1">
   <odin:fill></odin:fill> 
   <odin:buttonForToolBar text="导出明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
</odin:toolBar>	
<odin:editgrid  property="grid1" autoFill="false" topBarId="myToolBar1" bbarId="pagetoolbar"  title="已审核月结算信息"   
     url="/common/pageQueryAction.do?method=query"  pageSize="100" width="768" height="400" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>
  
  	<odin:gridDataCol name="aaz272" />
  	<odin:gridDataCol name="aae016" />
  	<odin:gridDataCol name="aka018" />
  	<odin:gridDataCol name="aka028" />
  	<odin:gridDataCol name="eae020" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aaz107" />
  	<odin:gridDataCol name="aae008" />
  	<odin:gridDataCol name="aae009" />
  	<odin:gridDataCol name="aae010" />
  	<odin:gridDataCol name="ake056" />
  	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="akb065" type="float"/>
  	<odin:gridDataCol name="akb079" type="float"/>
  	<odin:gridDataCol name="akb068" type="float"/>
  	<odin:gridDataCol name="ekb102" type="float"/>
  	<odin:gridDataCol name="ekb103" type="float"/>
  	<odin:gridDataCol name="ekb104" type="float"/> 
  	<odin:gridDataCol name="ekb105" type="float"/>
  	<odin:gridDataCol name="ekb108" type="float"/> 
  	<odin:gridDataCol name="ekb109" type="float"/>
  	<odin:gridDataCol name="ekb110" type="float"/>
  	<odin:gridDataCol name="ekb111" type="float"/>
  	<odin:gridDataCol name="akc264" type="float"/>
    <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
	<odin:gridColumn  header="月结算ID" dataIndex="aaz272" hidden="true" />
	<odin:gridColumn  header="审核状态" dataIndex="aae016"  codeType="EAZ002"  editor="select"  width="70"/>
	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false" hidden="true" width="60"/>
	<odin:gridColumn  header="险种类型" width="80" dataIndex="eae020" codeType="EAE0201" editor="select"/>
  	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="160"/>
  	<odin:gridColumn  header="定点机构" dataIndex="aaz107" hidden="true" width="160"/>
  	<odin:gridColumn  header="银行名称" dataIndex="aae008" width="160"/>
  	<odin:gridColumn  header="银行户名" dataIndex="aae009" width="160"/>
  	<odin:gridColumn  header="银行账号" dataIndex="aae010" width="160"/>
    <odin:gridColumn  header="月结算经办日期" dataIndex="ake056" width="100"/>
    <odin:gridColumn  header="开始日期" dataIndex="aae030" width="90"/>
    <odin:gridColumn  header="结束日期" dataIndex="aae031" width="90"/>
    <odin:gridColumn  header="总费用" dataIndex="akb065" width="80"/>
    <odin:gridColumn  header="住院次数" dataIndex="akb079" width="80"/>
    <odin:gridColumn  header="年终本地统筹基金拨付总额" dataIndex="akb068" width="80"/>
    <odin:gridColumn  header="月度结算按项目支付额合计" dataIndex="ekb102" width="80"/>
    <odin:gridColumn  header="月度DRGS支付额合计" dataIndex="ekb103" width="80"/>
    <odin:gridColumn  header="月度本地高倍率追加金额合计" dataIndex="ekb104" width="80"/>
    <odin:gridColumn  header="月度异地高倍率追加金额合计" dataIndex="ekb105" width="80"/>
    <odin:gridColumn  header="月度异地调整金额合计" dataIndex="ekb108" width="80"/>
    <odin:gridColumn  header="年终异地参保人调整金额" dataIndex="ekb109" width="80"/>
    <odin:gridColumn  header="年终DRGS统筹基金拨付总额" dataIndex="ekb110" width="80"/>
    <odin:gridColumn  header="年终DRGS清算金额" dataIndex="ekb111" width="80"/>
    <odin:gridColumn  header="实际支付金额" dataIndex="akc264" width="80"/>
    <odin:gridColumn  header="备注" dataIndex="aae013" width="120" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:editgrid>

<script type="text/javascript">
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}
Ext.onReady(function(){
	var date=SysParam.sysdate;
	document.all.ake056_ed.value=date.format('Y-m-d');
	document.all.ake056_bg.value=date.format('Y-m')+"-01";
	document.all.bfny.value=20201001;	
	document.all.bfny2.value=20201231;
	
});

var g_username='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>



