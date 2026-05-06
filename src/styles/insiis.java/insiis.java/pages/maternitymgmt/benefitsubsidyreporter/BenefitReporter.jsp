<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育津贴月结算报表</title>
<odin:head />
</head>

<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BenefitReporter.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<script>
      function doSave(){
	      alert('按钮单击事件触发！');     
	  }
</script>

<odin:form action="/com/insigma/siis/local/module/maternitymgmt/benefitsubsidymonthlyverify/SaveAction.do?method=save" method="post">
<table width="98%" align="center">
<tr>
<td>
<odin:groupBox title="查询条件">
	<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
	   		<td colspan="2">       
	    	<table>
	    	<tr>
	       		<odin:dateEdit property="aae0301" label="月结算经办日期" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
	     		<odin:dateEdit property="aae0311" label="-" size="20" onkeydown="doTab(this)" onblur="doAae031(this)" />		
			</tr>
			</table>
			<td>   
		   	<odin:select property="aae0441" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
		     	editor="true" tpl="odin.showSelCodeFtl" size="35" label="定点机构">		   
			</odin:select>	
			<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>	
			<odin:hidden property="aaz1071" />
			<odin:hidden property="akc2641" />
			<odin:hidden property="eae020" />
			<odin:hidden property="eke108" />
	   </tr>
	   <tr>	
	     
			<td colspan="6" align="right"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	   </tr>
	</table>
</odin:groupBox>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:toolBar property="myToolBar1">
<odin:fill></odin:fill>
<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo" isLast="true"  ></odin:buttonForToolBar>
</odin:toolBar>

	<odin:hidden property="aaz272" />
	<odin:hidden property="eaz002" />
	<odin:hidden property="akc2641" />
	<odin:hidden property="akb0901" />
	<odin:hidden property="akb020" />
	<odin:hidden property="aka018_1" />
	<odin:hidden property="aaz107_1" />
	<odin:hidden property="grid1Data" />
	<odin:hidden property="akb022" />
	<odin:hidden property="eae020" />
	<odin:hidden property="aae030" />
	<odin:hidden property="aae031" />
	<odin:hidden property="operatename" />
	<odin:hidden property="aka028" value="0" />  
	<odin:hidden property="eke108" />
	<odin:hidden property="flag"/>
	<odin:hidden property="eke108_1" />
	
	<odin:hidden property="type" />
	<odin:hidden property="param1" />
	
<odin:gridSelectColJs name="aka028" codeType="aka028"/>
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="eae020" codeType="eae020"/>
<odin:gridSelectColJs name="amc026" codeType="amc026"/>
<odin:gridSelectColJs name="aae008" codeType="aae008"/>
<odin:gridSelectColJs name="amc024" codeType="amc024"/>
<odin:gridSelectColJs name="aka107" codeType="aka107"/>

<odin:gridWithPagingTool property="grid1" autoFill="false" title="个人生育津贴拨付信息" width="780"  rowDbClick="doDbClick" height="400" 
	topToolBar="myToolBar1" url="/common/pageQueryAction.do?method=query" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>
  	<odin:gridDataCol name="aaz272" />
  	<odin:gridDataCol name="aka018" />
  	<odin:gridDataCol name="aka028" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aaz107" />
  	<odin:gridDataCol name="aae008" />
  	<odin:gridDataCol name="aae009" />
  	<odin:gridDataCol name="aae010" />
  	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="aae011" />
  	<odin:gridDataCol name="akb065" type="float"/>
  	<odin:gridDataCol name="ekb009" type="float"/>
  	<odin:gridDataCol name="akb079" type="float"/>
  	<odin:gridDataCol name="ekb014" type="float"/>
  	<odin:gridDataCol name="ekb015" type="float"/>
  	<odin:gridDataCol name="ake046" type="float"/>
  	<odin:gridDataCol name="akb068" type="float"/>
  	<odin:gridDataCol name="ekb001" type="float"/>
  	<odin:gridDataCol name="ekb002" type="float"/>
  	<odin:gridDataCol name="ekb005" type="float"/> 
  	<odin:gridDataCol name="ekb003" type="float"/>
  	<odin:gridDataCol name="ekb017" type="float"/> 
  	<odin:gridDataCol name="ekb004" type="float"/>
  	<odin:gridDataCol name="akb094" type="float"/>
  	<odin:gridDataCol name="akb082" type="float"/>
  	<odin:gridDataCol name="akb090" type="float"/>
  	<odin:gridDataCol name="ekb011" type="float"/>
  	<odin:gridDataCol name="akb069" type="float"/>
  	<odin:gridDataCol name="ekb020" type="float"/>
    <odin:gridDataCol name="ekb021" type="float"/>
    <odin:gridDataCol name="ekb022" type="float"/>
    <odin:gridDataCol name="ekb023" type="float"/>
    <odin:gridDataCol name="ekb024" type="float"/>
    <odin:gridDataCol name="ekb025" type="float"/>
    <odin:gridDataCol name="ekb026" type="float"/>
    <odin:gridDataCol name="ekb027" type="float"/>
    <odin:gridDataCol name="ekb028" type="float"/>
    <odin:gridDataCol name="ekb029" type="float"/>
    <odin:gridDataCol name="ake056" />
  	<odin:gridDataCol name="akc264" />
  	
  	<odin:gridDataCol name="ekb016"  type="float"/>
	<odin:gridDataCol name="ekb034"  type="float"/>
	<odin:gridDataCol name="ekb036"  type="float"/>
	<odin:gridDataCol name="ekb001"  type="float"/>
	<odin:gridDataCol name="ekb001a"  type="float"/>
	<odin:gridDataCol name="ekb001b"  type="float"/>
	<odin:gridDataCol name="akb070"  type="float"/>
	<odin:gridDataCol name="akb071"  type="float"/>
	<odin:gridDataCol name="eac001"  type="float"/>
  	<odin:gridDataCol name="aae030"  type="float"/>
  	
    <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true" hidden="true"/>
    <odin:gridColumn  header="月结算ID" dataIndex="aaz272" hidden="true" />
  	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60" hidden="true"/>
  	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka028" edited="false" hidden="true" width="60"/>
  	<odin:gridColumn  header="结算事件ID" dataIndex="aaz308" hidden="true" width="60"/>
	<odin:gridColumn  header="险种类型" width="80" dataIndex="eae020" codeType="EAE020" editor="select" hidden="true"/>
  	
  	<odin:gridColumn  header="打印" width="60" dataIndex="aaz308" edited="false" renderer="opsenoToRollbackUrl" />
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
  	<odin:gridColumn  header="手册号" dataIndex="eac001" width="80"/>
  	<odin:gridColumn  header="参保时间" dataIndex="aae030" width="60"/>
  	<odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" width="160"/>
  	<odin:gridColumn  header="银行名称" dataIndex="aae008" codeType="AAE008" editor="select" width="160"/>
  	<odin:gridColumn  header="银行户名" dataIndex="aae009" width="80"/>
  	<odin:gridColumn  header="银行账号" dataIndex="aae010" width="160"/>
  	
  	<odin:gridColumn  header="结算事件ID" dataIndex="aaz308" width="90" hidden="true"/>
    <odin:gridColumn  header="生育类型" dataIndex="amc026" codeType="amc026" editor="select" edited="false" width="160"/>
    <odin:gridColumn  header="出生日期" dataIndex="amc020" width="90"/>
    <odin:gridColumn  header="生育证号" dataIndex="amc021" width="100" hidden="true"/>
    <odin:gridColumn  header="出生证号" dataIndex="amc022" width="100" hidden="true"/>
    <odin:gridColumn  header="胎儿数" dataIndex="amc028" width="80" hidden="true"/>
    <odin:gridColumn  header="前12个月平均缴费基数" dataIndex="emc001" width="120" hidden="true"/>
    <odin:gridColumn  header="配偶社保编号" dataIndex="eac079" width="80" hidden="true"/>  
    <odin:gridColumn  header="配偶证件类型" dataIndex="eac080" width="80" hidden="true"/>
    <odin:gridColumn  header="配偶证件号码" dataIndex="eac081" width="80" hidden="true"/>
    <odin:gridColumn  header="配偶姓名" dataIndex="eac082" width="80" hidden="true"/>
    <odin:gridColumn  header="准生证核发部门" dataIndex="emc002" width="80" hidden="true"/>
    <odin:gridColumn  header="发证日期" dataIndex="emc003" width="90" hidden="true"/>
    <odin:gridColumn  header="生育医疗费补差" dataIndex="eac044" width="100"/>
    <odin:gridColumn  header="生育津贴" dataIndex="eac045" width="100"/> 
    <odin:gridColumn  header="社保拨付金额" dataIndex="eac046" width="100"/>
    <odin:gridColumn  header="备注" dataIndex="aae013" width="120" hidden="true"/>
    <odin:gridColumn  header="生育医疗类别" dataIndex="amc024" codeType="amc024" editor="select" width="100" hidden="true"/>
    <odin:gridColumn  header="生育医疗费用结算类型" dataIndex="aka107" codeType="aka107" editor="select" width="140" hidden="true"/>
    <odin:gridColumn  header="是否晚育" dataIndex="amc027" width="80" hidden="true" />
	<odin:gridColumn  header="是否符合计生政策" dataIndex="amc030" width="80" hidden="true"/>
    <odin:gridColumn  header="是否二孩及以上" dataIndex="amc031" width="100"  hidden="true" />
	<odin:gridColumn  header="单位预算性质" dataIndex="aaz313" width="80" hidden="true" />
	<odin:gridColumn  header="医疗机构编号" dataIndex="akb020" width="80" hidden="true"/>
	<odin:gridColumn  header="短信送达" dataIndex="alc200" width="80" hidden="true" />
    <odin:gridColumn  header="联系电话" dataIndex="aae005" width="80" hidden="true"/>
    <odin:gridColumn  header="邮寄送达" dataIndex="alc202" width="100" hidden="true"/>
    <odin:gridColumn  header="地址" dataIndex="aae006" editor="text" width="100" hidden="true" />
    <odin:gridColumn  header="邮编" dataIndex="aae007" editor="number" width="100"  hidden="true" />
    
    <odin:gridColumn  header="暂缓拨付" dataIndex="ekb011" width="80" hidden="true"/>
    <odin:gridColumn  header="支付暂缓拨付款" dataIndex="ekb029" editor="number" width="100" hidden="true"/>
    <odin:gridColumn  header="调整金额" dataIndex="ekb027" width="80" hidden="true"/>
    <odin:gridColumn  header="预留比例" dataIndex="akb082" width="80" hidden="true"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80" hidden="true"/>
    <odin:gridColumn  header="社保实付" dataIndex="akc264" width="100" hidden="true"/>
    <odin:gridColumn  header="诚信金扣款" dataIndex="akb070" width="100" hidden="true"/>
    <odin:gridColumn  header="阳光医保审核扣款" dataIndex="akb071" width="100" hidden="true"/>
    <odin:gridColumn  header="备注" dataIndex="aae013" width="120" isLast="true" hidden="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>



</td>
</tr>
</table>
</odin:form>
</odin:base>
<script>
Ext.onReady(function(){	
	var date=SysParam.sysdate;
	var date=SysParam.sysdate;
	document.all.aae0311.value=date.format('Y-m-d');
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+(mm)+"-01";		
			
	document.all.aae0301.value=sysdate;	
		 
	var filter='';
	if(MDParam.param1=='56'){
		document.getElementById("div1").style.display = "block";
		//document.getElementById("div2").style.display = "block";
		filter = "aaa102 in('5','6')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','5');
	} else if(MDParam.param1=='4'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		odin.setSelectValue('eae0201','20');
	} else if(MDParam.param1=='44'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		odin.setSelectValue('eae0201','20');
	} else if(MDParam.param1=='441'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		odin.setSelectValue('eae0201','20');
	}
	else{
		filter = "aaa102 in ('1')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','1');
		odin.setSelectValue('eae0201',MDParam.param1);
	}
});

function oncle(obj){
	if(obj.value==""){
		document.all.aaz1071.value=""; 
	}
}
</script>
</body>
</html>
<tags:SysParam/>

