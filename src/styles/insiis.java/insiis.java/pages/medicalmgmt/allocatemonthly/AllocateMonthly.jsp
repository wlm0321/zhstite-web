<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="allocateMonthly.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="saveTiaoZhenStub.js"></script>
<script type="text/javascript" src="savePlanStub.js"></script>
<script type="text/javascript" src="saveToAllStub.js"></script>

<script>
	  function doSave()
	  {
		  alert('按钮单击事件触发！');
	  }
</script>
<script> 
function check() { 
	var str=document.all.aae013.value;
	var realLength = 0, len = str.length, charCode = -1;
    for (var i = 0; i < len; i++) {
        charCode = str.charCodeAt(i);
        if (charCode >= 0 && charCode <= 128) realLength += 1;
        else realLength += 2;
    }
    if(len>500){
		alert("备注长度不能超过500，输入长度为"+realLength+"！");
	}
} 
</script> 


<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="生成月结算计划(<U>C</U>)"  handler="onSavePlan" iconCls="iconToolBarBtnCompute"/>
	<odin:separator />
	<odin:buttonForToolBar text="生成月结算数据(<U>C</U>)"  handler="onSave" iconCls="iconToolBarBtnCompute"/>
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>C</U>)" handler="doChange"  />
	<odin:separator />
	<odin:buttonForToolBar text="批量保存(<U>S</U>)" handler="savetoall" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocatemonthly/SaveAction.do?method=save" method="post">

<table width="98%" >
<tr><td>

<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%" cellpadding="0" cellspacing="0">
	<tr>	
		<td colspan="3">       
    	<table>
    	<tr>
      		<odin:dateEdit property="eke111_bg" label="&nbsp;&nbsp;&nbsp;&nbsp;登帐时间段" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
         	<odin:dateEdit property="eke111_ed" label="-" size="20" onkeydown="doTab(this)" onblur="doAae031(this)" />		
  		</tr>
		</table>
	 	<td>   	
	  		<odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
		     	editor="true" tpl="odin.showSelCodeFtl" size="35" label="定点机构">		   
			</odin:select>	
			<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
			<odin:hidden property="aaz107" />
	</tr>
	<tr>	
   		<td colspan="3">       
    	<table>
    	<tr>
       		<odin:dateEdit property="ake056_bg" label="月结算经办日期" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
     		<odin:dateEdit property="ake056_ed" label="-" size="20" onkeydown="doTab(this)" onblur="doAae031(this)" />		
		</tr>
		</table>
		<td>   
		<odin:select property="aka018" label="结算状态" editor="false" filter="aaa102 in('0','1')" value="0" codeType="AKA018" size="20" />    
	</tr>
    <tr>
		<td colspan="2" >
			<table id="div1">	
			<tr>
	  		<odin:select property="eae0201" label="险种类型" data="['20','职工医保'],['27','老办法'],['25','居民医保'],['100','全部']" value="20" 
	  			onchange="selecteae020();" size="21"/>
	  		</tr>
	        </table> 
		 </td>	
	    <td colspan="2" >
			<table id="div2" style="display:none" >		
			<tr>
	  		<odin:select property="akb0221" codeType="AKB022" label="结算类型" filter="aaa102 in('1','4','5','6')" 
	  			onchange="selectakb022()" editor="false" size="21"/>
	  		</tr>
	        </table> 
		 </td>	
		
		<odin:select property="ekf004" codeType="ekf004" label="&nbsp&nbsp&nbsp&nbsp管理员" disabled="false"  size="20"   ></odin:select>  
	 	 <td align="right" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	</tr>
	<tr>
		 <td colspan="3">
		 	<table id="div3" >
		 	<tr>
		 	<odin:dateEdit property="aae002" label="业务年月" format="Ym" required="true" size="20"  ></odin:dateEdit>
		 	</tr>
		 	</table>
		 </td>
	 	 <td colspan="1">
		   <odin:select property="drgs" data="['0','否'],['1','是']" label="DRGs机构" disabled="false"  size="20"   ></odin:select>  
		 </td>	
	</tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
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
	
	<odin:hidden property="eke108_1" />
	
	<odin:hidden property="type" />
	<odin:hidden property="param1" />
	<odin:hidden property="aka078" />
	
<odin:gridSelectColJs name="aka028" codeType="aka028"/>
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="eae020" codeType="eae0201"/>

<odin:grid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" width="780"  rowDbClick="doDbClick" height="280">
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
  	<odin:gridDataCol name="aka078" />
  	<odin:gridDataCol name="ekb038"  type="float"/>
  	<odin:gridDataCol name="ekb039"  type="float"/>
    <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
    <odin:gridColumn  header="月结算ID" dataIndex="aaz272" hidden="true" />
  	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false" hidden="true" width="60"/>
  	
	<odin:gridColumn  header="险种类型" width="80" dataIndex="eae020" codeType="EAE0201" editor="select"/>
  	
  	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="160"/>
  	<odin:gridColumn  header="定点机构" dataIndex="aaz107" hidden="true" width="160"/>
  	<odin:gridColumn  header="银行名称" dataIndex="aae008" width="160"/>
  	<odin:gridColumn  header="银行户名" dataIndex="aae009" width="160"/>
  	<odin:gridColumn  header="银行账号" dataIndex="aae010" width="160"/>
    <odin:gridColumn  header="经办人" dataIndex="aae011" width="90"/>
    <odin:gridColumn  header="月结算经办日期" dataIndex="ake056" width="100"/>
    <odin:gridColumn  header="登帐开始日期" dataIndex="aae030" width="90"/>
    <odin:gridColumn  header="登帐结束日期" dataIndex="aae031" width="90"/>
    <odin:gridColumn  header="总费用" dataIndex="akb065" width="80"/>
    <odin:gridColumn  header="门诊次数" dataIndex="ekb009" width="80"/>
    <odin:gridColumn  header="住院次数" dataIndex="akb079" width="80"/>  
    <odin:gridColumn  header="家庭病床次数" dataIndex="ekb022" width="80"/>  
    <odin:gridColumn  header="规定病次数" dataIndex="ekb021" width="80"/>  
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
<!--		注：ekb001 当险种是职工医保或者老办法时 ekb001叫做补充保险 当险种是居民医保时 ekb001叫做大病保险-->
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
    <odin:gridColumn  header="社保实付" dataIndex="akc264" width="100"/>
    <odin:gridColumn  header="诚信金扣款" dataIndex="akb070" width="100"/>
    <odin:gridColumn  header="工会互助" dataIndex="ekb038" width="100"/>
    <odin:gridColumn  header="大病无忧" dataIndex="ekb039" width="100"/>
    <odin:gridColumn  header="阳光医保审核扣款" dataIndex="akb071" width="100"/>
    <odin:gridColumn  header="就诊方式" dataIndex="aka078" hidden="true" />
    <odin:gridColumn  header="备注" dataIndex="aae013" width="120" isLast="true"/>
 
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>

<odin:groupBox title="拨付详细信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:textEdit property="aae044_1" label="定点机构"  readonly="true" size="12"/>
	     	<odin:textEdit property="aae030_1" label="登帐开始时间"  readonly="true" size="12"/>
	     	<odin:textEdit property="aae031_1" label="登帐结束时间"  readonly="true" size="12"/>
	     	<odin:textEdit property="ekb009" label="门诊次数"  readonly="true" size="12"/> 
	   	</tr>
	   	<tr>
	     	<odin:textEdit property="akb079"   label="住院次数"  readonly="true" size="12"/>
	     	<odin:textEdit property="ekb021"   label="规定病次数"  readonly="true" size="12"/>
	     	<odin:textEdit property="ekb022"   label="家庭病床次数"  readonly="true" size="12"/>
         	<odin:textEdit property="akb065"   label="总费用"    readonly="true" size="12"/>
	   	</tr>
	   	<tr>
	     	<odin:textEdit property="ekb014" label="当年账户"    readonly="true" size="12"/>
	     	<odin:textEdit property="ekb015" label="历年账户"  readonly="true" size="12"/>
	     	<odin:textEdit property="ake046" label="共济账户"  readonly="true" size="12"/>
	     	<odin:textEdit property="akb068" label="统筹基金"  readonly="true" size="12"/> 
	   	</tr>
	   	<tr>
	     	<odin:textEdit property="ekb002" label="公务员补助"  readonly="true" size="12"/>
	     	<odin:textEdit property="ekb005" label="单位补助"  readonly="true" size="12"/>
	     	<odin:textEdit property="ekb017" label="二乙基金"  readonly="true" size="12"/>
	     	<odin:textEdit property="ekb004" label="劳模基金"  readonly="true" size="12"/>
	   	</tr>
	   	 <tr>
	     	<odin:textEdit property="ekb003" label="离休基金"  readonly="true" size="12"/> 
			<odin:textEdit property="ekb036" label="残保基金" readonly="true" size="12"/>
			<odin:textEdit property="ekb034" label="优抚基金" readonly="true" size="12"/>
			<odin:textEdit property="ekb016" label="民政救助" readonly="true" size="12"/>
		</tr>
	   	<tr>
			<odin:textEdit property="ekb001" label="补充保险" readonly="true" size="12"/> 
	   		<odin:textEdit property="ekb001a" label="大病保险" readonly="true" size="12"/>  
	     	<odin:textEdit property="jbjjx" label="基保基金项"  readonly="true" size="12"/> 
	     	<odin:textEdit property="akb094" label="社保支付合计"  readonly="true" size="12"/> 
	    </tr>
	    <tr>
	     	<odin:textEdit property="hjzf" label="合计支付"  readonly="true" size="12"/>
	     	<odin:textEdit property="ekb001b" label="补充大病" readonly="true" size="12"/>
<!--	     	<odin:textEdit property="ekb001" label="补充支付"  readonly="true" size="12"/>-->
	   	 	<odin:textEdit property="akb069" label="审核扣款(明细)" readonly="true" size="12"/>
		</tr> 
	     	<odin:numberEdit property="ekb020" label="审核扣款"  decimalPrecision="2"   style="color:#FF0000;"  onchange="ekb020Change(this)" size="12"/>
	      	<odin:numberEdit property="ekb028" label="扣除定金"  decimalPrecision="2"   style="color:#FF0000;"  onchange="ekb028Change(this)" size="12"/>
	     	<odin:numberEdit property="ekb011" label="暂缓拨付"   style="color:#FF0000;"  decimalPrecision="2"  onchange="ekb011Change(this)" size="12"/>
	      	<odin:numberEdit property="ekb029" label="支付暂缓拨付款"   style="color:#FF0000;"  decimalPrecision="2"  onchange="ekb029Change(this)" size="12"/>
		<tr>   
	      	<odin:numberEdit property="ekb027" label="调整金额"   style="color:#FF0000;"  decimalPrecision="2"  onchange="ekb027Change()" size="12"/>
         	<odin:textEdit property="akb082" label="预留比例"  readonly="true" size="12"/>
	    	<odin:textEdit property="akb090" label="预留金额"  readonly="true" size="12"/>
	    	<odin:textEdit property="akc264" label="社保实付总额"     readonly="true" size="12"/>
		</tr>
		<tr>   
         	<odin:numberEdit property="akb070" label="诚信金扣款"  decimalPrecision="2"   style="color:#FF0000;"  onchange="akb070Change(this)" size="12"/>
	    	<odin:numberEdit property="akb071" label="阳光医保审核扣款"  decimalPrecision="2"   style="color:#FF0000;"  onchange="akb071Change(this)" size="12"/>
	    	<odin:textEdit property="ekb038" label="工会互助" readonly="true" size="12"/>
	    	<odin:textEdit property="ekb039" label="大病无忧" readonly="true" size="12"/>
		</tr>
	   <odin:textarea property="aae013" label="备注" maxlength="250" rows="3" cols="135" colspan="8" onchange="check();"></odin:textarea>
	 </table> 
</odin:groupBox>
</odin:form>
<script>
Ext.onReady(function(){	
	var date=new Date();
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;
	var eke111_bg=date.getFullYear()+"-"+(mm)+"-01";
	var eke111_ed=date.getFullYear()+"-"+mm+"-"+dd;
	document.all.ake056_bg.value=eke111_bg;
	document.all.ake056_ed.value=eke111_ed;
	document.all.eke111_bg.value=eke111_bg;
	document.all.eke111_ed.value=eke111_ed;
	var filter='';
	if(MDParam.param1=='56'){
		document.getElementById("div1").style.display = "block";
		document.getElementById("div2").style.display = "block";
		filter = "aaa102 in('5','6')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','5');
		document.all.eae020.value='20';	
		document.all.eke108.value='20';	
		document.all.akb022.value='5';
	} else if(MDParam.param1=='4'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		document.all.eae020.value='20';	
		document.all.eke108.value='20';	
		document.all.akb022.value='4';
	} else if(MDParam.param1=='44'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		document.all.eae020.value='20';	
		document.all.eke108.value='20';	
		document.all.akb022.value='4';
	} else if(MDParam.param1=='441'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		document.all.eae020.value='20';	
		document.all.eke108.value='20';	
		document.all.akb022.value='4';
	}
	else{
		filter = "aaa102 in('1')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','1');
		odin.setSelectValue('eae0201',MDParam.param1);
		document.all.eae020.value=MDParam.param1;
		document.all.eke108.value=MDParam.param1;
		document.all.akb022.value='1';	
	}
	document.all.param1.value = MDParam.param1;
});
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}
</script>
</odin:base>
</body>
</html>

