<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>年度清算审核</title>
<odin:head />
</head>

<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/js/UtilJs.js"></script>
<script type="text/javascript" src="yearClearVerify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script>
	function doSave(){
		alert('按钮单击事件触发！');     
	}
</script>

<odin:toolBar property="floatToolBar"  applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="审核通过(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:fill/>
	<odin:buttonForToolBar text="批量审核通过(<U>S</U>)" handler="savetoall" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="审核不通过(<U>U</U>)" handler="saveNoPass" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" align="center">
<tr>
  <td>
<odin:groupBox title="查询条件">
	<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	   		<td colspan="2">       
	    	<table>
	    	<tr>
	       		<odin:dateEdit property="aae0301" label="年度清算经办日期" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
	     		<odin:dateEdit property="aae0311" label="-" size="20" onkeydown="doTab(this)" onblur="doAae031(this)" />		
			</tr>
			</table>
			<td>   		
		 	<odin:select property="aae0441" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" 
		     	tpl="odin.showSelCodeFtl" size="35" label="定点机构">		   
  		 	</odin:select>	
  		 	<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>	
   		 	<odin:hidden property="aaz1071" />
		 	<odin:hidden property="akc2641" />
	   </tr>
	   <tr>	
	   		<td colspan="12">
	    	<table>
	    	<tr>
				<odin:select property="aka0181" codeType="EKZ025Y" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;复审状态"  
					editor="false" filter="aaa102 in ('4','5')" value="4"  size="15"/> 
				<odin:select property="ekf004" codeType="ekf004" label="&nbsp;&nbsp;&nbsp;&nbsp;管理员" disabled="false" size="15" ></odin:select>  
		  		<odin:select property="eae0201" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;险种类型" 
		  			data="['20','职工医保'],['27','老办法'],['25','居民医保'],['100','全部']" value="20" 
		  			 editor="false" size="15"/>
			</tr>
			</table>
		 	<td colspan="2" align="right"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
			<td>
       </tr>
	</table>
</odin:groupBox>
<odin:hidden property="aka0281" value="0" />
<odin:hidden property="aae016" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/yearclearverify/SaveAction.do?method=save" method="post">
<odin:hidden property="grid1Data" />
<odin:gridSelectColJs name="aka028" codeType="aka028"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aae016" codeType="EAZ002"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka018" codeType="aka018"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae0201"/>

<odin:grid property="grid1" autoFill="false" title="月结算信息" width="768" height="200" rowDbClick="doDbClick">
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
        {
	        data:[]
	    }
</odin:gridJsonData>
</odin:grid>
<odin:groupBox title="拨付详细信息">
	<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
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
	  <tr> 
      	 <odin:textEdit property="aae013"  label="备注"  size="88" colspan="8" ></odin:textEdit>
	  	 <odin:hidden property="aae016" />
	     <odin:hidden property="aaz107" />
	     <odin:hidden property="aaz272" />
	     <odin:hidden property="eka024" />
	     <odin:hidden property="eaz002" />
	     <odin:hidden property="flag"/>
	   </tr>
	 </table>
</odin:groupBox>
</odin:form>
</td>
</tr>
</table>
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

