<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>死亡人员批量终止</title>
<odin:head/>
<script type="text/javascript" src="deadpersonterminate.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/deadpersonterminate/SaveAction.do?method=save" method="post">

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查找(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="100%" align="center" >  
				<tr>
					<td>
						<odin:groupBox title="人员信息">
						<table width="100%"  cellpadding="0" cellspacing="0" >
						<odin:tabLayOut/>  
						    <tr>
					   			<odin:textEdit property="aae002" label="业务期"   required="true" />
					   			<td><odin:select property="eaz998" label="人员类型"    codeType="eaz998" size="24" required="true"  /></td><td></td>
						   </tr>																					
						   <tr>
					   			
					   			<td></td><td></td>
						   </tr>			    		   			    		   
						</table>
						</odin:groupBox>
				   </td>	
				</tr>    
	
			<odin:hidden property="saveData"/>	      
</table>


<odin:gridSelectColJs name="eaz998" codeType="EAZ998" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs> 

   			<odin:toolBar property="myToolBar2">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>				   		
			<odin:editgrid property="list" topBarId="myToolBar2" title="人员列表" width="770" height="440" autoFill="false"  sm="row" url="/common/pageQueryAction.do?method=query">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="check" />
					<odin:gridDataCol name="aac001"/>	
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" /> 
					<odin:gridDataCol name="aaz001" /> 
					<odin:gridDataCol name="szf" /> 
					<odin:gridDataCol name="aac013" /> 
					<odin:gridDataCol name="aaz159" /> 
					<odin:gridDataCol name="eaz998"  isLast="true"/> 				
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
					<odin:gridColumn  header="人员内码"  dataIndex="aac001" width="120" hidden="true"/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="120"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="120"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
			  		<odin:gridColumn  header="" dataIndex="aaz001" width="150" hidden="true"/>
			  		<odin:gridColumn  header="" dataIndex="aaz159" width="150" hidden="true"/>
			  		<odin:gridColumn  header="丧葬费" dataIndex="szf" width="100" />
			  		<odin:gridColumn  header="户籍" dataIndex="aac013" codeType="AAC013" editor="select" edited="false"   />
			  		<odin:gridColumn  header="信息" dataIndex="eaz998" codeType="EAZ998" editor="select" edited="false"   width="200" isLast="true" />
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>		
			</odin:editgrid>
			
<script>
	Ext.onReady(function(){
	
		document.all.aae002.value = SysParam.pyym;

	});	
	
				
			
			
</script>	
</odin:form>		
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

