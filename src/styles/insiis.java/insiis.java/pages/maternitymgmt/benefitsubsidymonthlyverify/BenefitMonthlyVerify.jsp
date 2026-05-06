<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育津贴月结算审核</title>
<odin:head />
</head>

<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BenefitMonthlyVerify.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<script type="text/javascript" src="save0Stub.js"></script>
<script type="text/javascript" src="save1Stub.js"></script>
<script>
      function doSave(){
	      alert('按钮单击事件触发！');     
	  }
</script>

<odin:toolBar property="floatToolBar"  applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="批量审核通过(<U>S</U>)" handler="savetoall" iconCls="iconToolBarBtnSave" disabled="true"/>
	<odin:separator />
	<odin:buttonForToolBar text="审核通过(<U>S</U>)"    handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="审核不通过(<U>U</U>)"  handler="saveNoPass" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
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
	   		<td colspan="2">       
	    	<table>
	    	<tr>
				<odin:select property="aka0181" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;审核状态" 
					data="['2','待审核'],['3','审核通过']" editor="false" value="2"  size="15"/> 
				<odin:select property="ekf004" codeType="ekf004" label="&nbsp;&nbsp;&nbsp;&nbsp;管理员" disabled="false" size="15" ></odin:select>  
			</tr>
			</table>
			</td>
			<td colspan="2" >  </td> 
	   <tr>	
	     
		    <td colspan="2" >
				<table id="div1"  >	
				<tr>	
		  		<odin:select property="eae0201" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;险种类型" 
		  			data="['40','生育']" value="40" editor="false" size="15"/>
		  		<odin:select property="akb0221" codeType="AKB022" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;结算类型" filter="aaa102 in('1','4','5','6')"
		  			onchange="selectakb022()" editor="false" size="15"/>
		  		</tr>
		        </table> 
			 </td>	
			<td colspan="2" align="right"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	   </tr>
	</table>
</odin:groupBox>  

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

<odin:grid property="grid1" autoFill="false" title="个人生育津贴拨付信息" width="780"  rowDbClick="doDbClick" height="280">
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
  	
    <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
    <odin:gridColumn  header="月结算ID" dataIndex="aaz272" hidden="true" />
  	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka028" edited="false" hidden="true" width="60"/>
  	<odin:gridColumn  header="结算事件ID" dataIndex="aaz308" hidden="true" width="60"/>
	<odin:gridColumn  header="险种类型" width="80" dataIndex="eae020" codeType="EAE020" editor="select"/>
  	
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
  	<odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" width="160"/>
  	<odin:gridColumn  header="银行名称" dataIndex="aae008" codeType="AAE008" editor="select" width="160"/>
  	<odin:gridColumn  header="银行户名" dataIndex="aae009" width="80"/>
  	<odin:gridColumn  header="银行账号" dataIndex="aae010" width="160"/>
  	
  	<odin:gridColumn  header="结算事件ID" dataIndex="aaz308" width="90" hidden="true"/>
    <odin:gridColumn  header="生育津贴类别" dataIndex="amc026" codeType="amc026" editor="select" edited="false" width="160"/>
    <odin:gridColumn  header="生育发生日期" dataIndex="amc020" width="90"/>
    <odin:gridColumn  header="生育证号" dataIndex="amc021" width="100"/>
    <odin:gridColumn  header="出生证号" dataIndex="amc022" width="100"/>
    <odin:gridColumn  header="胎儿数" dataIndex="amc028" width="80"/>
    <odin:gridColumn  header="前12个月平均缴费基数" dataIndex="emc001" width="120"/>
    <odin:gridColumn  header="配偶社保编号" dataIndex="eac079" width="80"/>  
    <odin:gridColumn  header="配偶证件类型" dataIndex="eac080" width="80"/>
    <odin:gridColumn  header="配偶证件号码" dataIndex="eac081" width="80"/>
    <odin:gridColumn  header="配偶姓名" dataIndex="eac082" width="80"/>
    <odin:gridColumn  header="准生证核发部门" dataIndex="emc002" width="80"/>
    <odin:gridColumn  header="发证日期" dataIndex="emc003" width="90"/>
    <odin:gridColumn  header="生育医疗费" dataIndex="eac044" width="100"/>
    <odin:gridColumn  header="生育津贴" dataIndex="eac045" width="100"/> 
    <odin:gridColumn  header="支付总额" dataIndex="eac046" width="100"/>
    <odin:gridColumn  header="备注" dataIndex="aae013" width="120"/>
    <odin:gridColumn  header="生育医疗类别" dataIndex="amc024" codeType="amc024" editor="select" width="100"/>
    <odin:gridColumn  header="生育医疗费用结算类型" dataIndex="aka107" codeType="aka107" editor="select" width="140"/>
    <odin:gridColumn  header="是否晚育" dataIndex="amc027" width="80" />
	<odin:gridColumn  header="是否符合计生政策" dataIndex="amc030" width="80"/>
    <odin:gridColumn  header="是否二孩及以上" dataIndex="amc031" width="100"  />
	<odin:gridColumn  header="单位预算性质" dataIndex="aaz313" width="80" />
	<odin:gridColumn  header="医疗机构编号" dataIndex="akb020" width="80"/>
	<odin:gridColumn  header="短信送达" dataIndex="alc200" width="80" />
    <odin:gridColumn  header="联系电话" dataIndex="aae005" width="80"/>
    <odin:gridColumn  header="邮寄送达" dataIndex="alc202" width="100"/>
    <odin:gridColumn  header="地址" dataIndex="aae006" editor="text" width="100" />
    <odin:gridColumn  header="邮编" dataIndex="aae007" editor="number" width="100"  />
    
    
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
</odin:grid>






<!--<odin:hidden property="aka0281"  value="0" />
<odin:gridSelectColJs name="aka028" codeType="aka028"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aka018" codeType="aka018"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz002" codeType="eaz002"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae0201"/>

<odin:grid property="grid1" autoFill="false" title="月结算信息" width="768" height="200" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>  
  <odin:gridDataCol name="aka018" />
  <odin:gridDataCol name="aka028" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="aae008" />
  <odin:gridDataCol name="aae009" />
  <odin:gridDataCol name="aae010" />
  <odin:gridDataCol name="eaz002" />
  <odin:gridDataCol name="aae016" />
  <odin:gridDataCol name="ake056" /> 
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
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
  
  <odin:gridDataCol name="ekb016"  type="float"/>
  <odin:gridDataCol name="ekb034"  type="float"/>
  <odin:gridDataCol name="ekb036"  type="float"/>
  <odin:gridDataCol name="ekb001"  type="float"/>
  <odin:gridDataCol name="ekb001a"  type="float"/>
  <odin:gridDataCol name="ekb001b"  type="float"/>
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="akb070"  type="float"/>
  <odin:gridDataCol name="akb071"  type="float"/>
  
  <odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
 
  	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false"  width="60"/>
  	<odin:gridColumn  header="初审状态" dataIndex="eaz002" codeType="eaz002"  editor="select" width="70"/>
  	
	<odin:gridColumn  header="险种类型" width="80" dataIndex="eae020" codeType="EAZ0201" editor="select"/>
  	
  	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="80"/>
  	<odin:gridColumn  header="银行名称" dataIndex="aae008" width="80"/>
  	<odin:gridColumn  header="银行户名" dataIndex="aae009" width="80"/>
  	<odin:gridColumn  header="银行账号" dataIndex="aae010" width="80"/>
	<odin:gridColumn  header=" " dataIndex="aae016" hidden="true" width="70"/>
	<odin:gridColumn  header="月结算经办日期" dataIndex="ake056" width="90"/>
    <odin:gridColumn  header="登帐开始日期" dataIndex="aae030" width="80"/>
    <odin:gridColumn  header="登帐结束日期" dataIndex="aae031" width="80"/>
    <odin:gridColumn  header="总费用" dataIndex="akb065" width="80"/>
    <odin:gridColumn  header="门诊次数" dataIndex="ekb009" width="80"/>
    <odin:gridColumn  header="住院次数" dataIndex="akb079" width="80"/>  
    <odin:gridColumn  header="当年账户" dataIndex="ekb014" width="80"/>
    <odin:gridColumn  header="历年账户" dataIndex="ekb015" width="80"/>
    <odin:gridColumn  header="共济账户" dataIndex="ake046" width="80"/>
    <odin:gridColumn  header="统筹基金" dataIndex="akb068" width="60"/>
    <odin:gridColumn  header="公务员补助" dataIndex="ekb002" width="80"/> 
    <odin:gridColumn  header="单位补助" dataIndex="ekb005" width="80"/>
     <odin:gridColumn  header="二乙基金" dataIndex="ekb017" width="80"/>
    <odin:gridColumn  header="劳模基金" dataIndex="ekb004" width="80"/>
    <odin:gridColumn  header="离休基金" dataIndex="ekb003" width="80"/>
    
    <odin:gridColumn  header="残保基金" width="80" dataIndex="ekb036" />
	<odin:gridColumn  header="优抚基金" width="80" dataIndex="ekb034" />
	<odin:gridColumn  header="民政救助" width="80" dataIndex="ekb016" />
		注：ekb001 当险种是职工医保或者老办法时 ekb001叫做补充保险 当险种是居民医保时 ekb001叫做大病保险
	<odin:gridColumn  header="补充保险" width="80" dataIndex="ekb001" />
	<odin:gridColumn  header="大病保险" width="80" dataIndex="ekb001a" />
    
    <odin:gridColumn  header="社保支付" dataIndex="akb094" width="80"/>
    <odin:gridColumn  header="补充大病" dataIndex="ekb001b" width="100"/>
	<odin:gridColumn  header="审核扣款(明细)" dataIndex="akb069" editor="text" width="100"  />
	<odin:gridColumn  header="审核扣款" dataIndex="ekb020" editor="number" width="100"  />
	<odin:gridColumn  header="扣除定金" dataIndex="ekb028" editor="number" width="100"  />
    <odin:gridColumn  header="暂缓拨付" dataIndex="ekb011" width="80"/>
    <odin:gridColumn  header="支付暂缓拨付款" dataIndex="ekb029" editor="number" width="100"  />
    <odin:gridColumn  header="调整金额" dataIndex="ekb027" width="80"/>
    <odin:gridColumn  header="预留比例" dataIndex="akb082" width="80"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80"/>
    <odin:gridColumn  header="诚信金扣款" dataIndex="akb070" width="100"/>
    <odin:gridColumn  header="阳光医保审核扣款" dataIndex="akb071" width="100"/>
	<odin:gridColumn  header="社保实付总额" dataIndex="akc264" width="80" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>

-->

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

