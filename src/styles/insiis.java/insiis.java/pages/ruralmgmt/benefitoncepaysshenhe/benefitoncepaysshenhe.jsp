<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保征缴一次性支付</title>
<odin:head/>
<script type="text/javascript" src="benefitoncepaysshenhe.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/ruralmgmt/benefitoncepaysshenhe/ChushenAction.do?method=chushen" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<U>C</U>)"  handler="setgrid1" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

	   <odin:groupBox title="查询信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
 					<tags:BasicCorpInfoSimple  dispWidth="255"  selectSuccess="doChange"/>
 					<odin:select property="eab009" label="镇" codeType="EAB009"></odin:select>   			
		   		</tr>
				<tr> 
					<odin:dateEdit property="kssj" label="开始时间"></odin:dateEdit>
					<odin:dateEdit property="jssj" label="结束时间"></odin:dateEdit>
					<odin:select property="jbr" label="经办人" codeType="AAE011" maxHeight="100"/>
				</tr>
		   </table>
		</odin:groupBox>
<odin:hidden property="rizhi"/>
<odin:hidden property="grid1Date"/>
<odin:hidden property="aac001"/>

<odin:gridWithPagingTool  property="grid1"  title="农保终止信息" rowDbClick="doDbClick" width="783" height="436" url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check"/>
		<odin:gridDataCol name="opseno"/>
	    <odin:gridDataCol name="aac001"/>
	    <odin:gridDataCol name="eac001"/>
 		<odin:gridDataCol name="aac003"/>	     
	  	<odin:gridDataCol name="aae135"/>
        <odin:gridDataCol name="zfje" />
        <odin:gridDataCol name="operatorname"/>   
        <odin:gridDataCol name="aae036"/>  
	  	<odin:gridDataCol name="seno" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
		<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>
    	<odin:gridColumn  header="业务流水号" dataIndex="opseno"  width="50"/> 
    	 <odin:gridColumn  header="aac001" dataIndex="aac001"  width="50" hidden="true"/> 	
	  	<odin:gridColumn  header="社保编号" dataIndex="eac001"  width="80" />
	  	<odin:gridColumn  header="姓名" dataIndex="aac003"  width="100"  /> 	
		<odin:gridColumn  header="身份证" dataIndex="aae135"  width="130"/>
	    <odin:gridColumn  header="支付金额" width="80" dataIndex="zfje" edited="false"/>
	    <odin:gridColumn  header="操作员" width="100" dataIndex="operatorname" edited="false" width="50" />
	  	<odin:gridColumn  header="时间" dataIndex="aae036"  width="100" /> 	
	  	<odin:gridColumn  header="aaz002" dataIndex="seno"  width="50" isLast="true" hidden="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:gridWithPagingTool>

</odin:form>
</odin:base>
<script>
Ext.onReady(
	
);
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


