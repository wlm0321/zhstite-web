<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="jgbrenyuantb.js"></script>
<script type="text/javascript" src="getListStub.js"></script>
<script type="text/javascript" src="checkpiliangStub.js"></script>
<script defer="defer" language="javascript"> 


</script>  

</head>
<body>

<odin:base>  

	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询"  handler="doQuery" />	
	<odin:buttonForToolBar text="校验"  handler="jyan" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
	</table>
	
	<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/jgbrenyuantb/SaveAction.do?method=save" method="post">
	            	
	 
	 
	<odin:groupBox title="查询条件">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
				    <odin:textEdit property="aab998" label="机关保单位编码" ></odin:textEdit>
					<odin:textEdit property="aab030" label="税号" ></odin:textEdit>
	              	<odin:textEdit property="aab069_" label="单位名称" ></odin:textEdit> 
				</tr>
				<tr>
					
	              	<odin:textEdit property="aac147" label="个人身份证" ></odin:textEdit>
	              	<odin:hidden property="saveData"/>
	             </tr>
		    </table>
	 </odin:groupBox>
	 
	
     
	</odin:form>
		
	
	<odin:editgrid property="grid" topBarId="myToolBar1"  title="参保人员" width="780" height="350" autoFill="false" >
		<odin:gridJsonDataModel>
  		<odin:gridDataCol name="check" />
  		<odin:gridDataCol name="aac001" />
  		<odin:gridDataCol name="aab001" />
  		<odin:gridDataCol name="aab030_" />
  		<odin:gridDataCol name="aac003" />
  		<odin:gridDataCol name="aac147" />  
  		<odin:gridDataCol name="aab069"/>
  		<odin:gridDataCol name="aae180"/>
  		<odin:gridDataCol name="error" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	    <odin:gridRowNumColumn />
	    <odin:gridColumn  header="selectall" gridName="grid"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
	    <odin:gridColumn  header="人员编号"  dataIndex="aac001" width="50" edited="false" hidden="true"/>
	    <odin:gridColumn  header="单位编号"  dataIndex="aab001" width="50" edited="false" hidden="true"/>
	    <odin:gridColumn  header="税号"  dataIndex="aab030_" width="50" edited="false" hidden="true"/>
	    <odin:gridColumn  header="姓名"  dataIndex="aac003" width="70" edited="false"/>
	    <odin:gridColumn  header="身份证号" dataIndex="aac147" width="150" edited="false" />
	    <odin:gridColumn  header="单位名称"  dataIndex="aab069" width="150" edited="false"/>
	    <odin:gridColumn  header="缴费基数"  dataIndex="aae180" width="80"  edited="false"/>
	   	<odin:gridColumn  header="备注" dataIndex="error" isLast="true" width="500" edited="false"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]       
	    }
	</odin:gridJsonData>		
	</odin:editgrid>
	

</odin:base>
</body>
</html>



