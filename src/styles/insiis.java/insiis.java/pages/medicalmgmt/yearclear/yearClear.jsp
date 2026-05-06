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
<script type="text/javascript" src="<%=request.getContextPath()%>/js/UtilJs.js"></script>
<script type="text/javascript" src="yearClear.js"></script> 
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="saveTiaoZhenStub.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/yearclear/SaveAction.do?method=save" method="post">

<table width="98%" >
<tr><td>

<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%" cellpadding="0" cellspacing="0">
	<tr>	
      		<odin:textEdit property="aae001" label="清算年度" maxlength="4" onchange="aae001Change()" required="true" size="12"/>	
	  		<odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
		     	editor="true" tpl="odin.showSelCodeFtl" size="35" label="定点机构">		   
			</odin:select>	
			<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
			<odin:hidden property="aaz107" />
		<odin:select property="ekf004" codeType="ekf004" label="&nbsp&nbsp&nbsp&nbsp管理员" disabled="false"  size="20"   ></odin:select>  
	</tr>
	<tr>	
   		<td colspan="4">       
    	<table>
    	<tr>
       		<odin:dateEdit property="ake056_bg" label="月结算经办日期" size="20"    />
     		<odin:dateEdit property="ake056_ed" label="-" size="20"   />		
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
		
	 	 <td align="right" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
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
  	<odin:gridDataCol name="aae011" />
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
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>

<odin:groupBox title="拨付详细信息">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:textEdit property="aae044_1" label="定点机构"  readonly="true" size="50" colspan="4" />
	     	<odin:textEdit property="aae030_1" label="开始时间"  readonly="true" size="11"/>
	     	<odin:textEdit property="aae031_1" label="结束时间"  readonly="true" size="11"/>
	   	</tr>
	   	<tr>
	       <odin:textEdit property="akb079"   label="住院次数"  readonly="true" size="11"/>
           <odin:textEdit property="akb065"   label="总费用"    readonly="true" size="11"/>
	       <odin:textEdit property="akb068"   label="月度统筹基金拨付总额"  readonly="true" size="11"/> 
	       <odin:textEdit property="ekb102"   label="月度按项目支付总额"  readonly="true" size="11"/>
	   	</tr>
	   	<tr> 
	     	<odin:textEdit property="ekb103" label="月度DRGS支付总金额"  readonly="true" size="11"/> 
	     	<odin:textEdit property="ekb104" label="月度本地追加总金额"  readonly="true" size="11"/>
	   	    <odin:textEdit property="ekb105" label="月度异地追加总金额"  readonly="true" size="11"/>
	        <odin:textEdit property="ekb108" label="月度异地调整总金额"  readonly="true" size="11"/>  
	   	</tr>
	   	<tr>
	   	    <odin:textEdit property="ekb109" label="年终异地调整金额" readonly="true" size="11"/> 
	   	    <odin:textEdit property="ekb110" label="年终DRGS统筹基金总额"  readonly="true" size="11"/>
	     	<odin:textEdit property="ekb111" label="年终DRGS清算金额"  readonly="true" size="11"/> 
	    	<odin:textEdit property="akc264" label="社保实付总额"     readonly="true" size="11"/>
	   	</tr>
	   <odin:textarea property="aae013" label="备注" maxlength="250" rows="3" cols="120" colspan="8" onchange="check();"></odin:textarea>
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
	document.all.aae001.value=date.getFullYear()-1;
	document.all.eke108.value='20';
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

