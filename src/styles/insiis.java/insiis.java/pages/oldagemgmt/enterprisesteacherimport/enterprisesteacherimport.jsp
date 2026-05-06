<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>国企职教幼教退休人员补贴</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="enterprisesteacherimport.js"></script>
<script type="text/javascript" src="verificationInformationStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
<!--	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	-->
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
		<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterprisesteacherimport/SaveAction.do?method=save" method="post" >
		<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
		</table>
			<table>
		<tr>
		<odin:hidden property="aac001"/>
		<odin:hidden property="aac003"/>
		<odin:hidden property="aae135"/>
		<odin:hidden property="flag"/>
		<odin:hidden property="flag2" value="-1"/>
		</tr>
		</table>
			<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
<odin:groupBox title="单个人录入">
	<table width="100%">
       <tr>
       		<odin:numberEdit property="eic029" label="原补贴标准" />
       		<odin:numberEdit property="eic032" label="现实行发放补贴标准" />
       </tr>
       <tr>
       		<odin:select property="aac014" label="职称" codeType="AAC014"/>
       		<odin:select property="eic026" label="职务" codeType="EIC026"/>
       </tr>
	</table>
</odin:groupBox>

		<odin:groupBox title="导盘(盘片格式<姓名><身份证>)" >
				<table  border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				     <td nowrap="nowrap"><odin:checkbox label="使用导盘" property="checkFlag" onclick="changeFlag2()" /></td>
				   </tr>			    		   
				</table>
		</odin:groupBox>
	
	<odin:tab id="tab" width="100%"   height='500'  width="780" >

 	<odin:tabModel>
       <odin:tabItem title="正确账号列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel> 
   
<odin:tabCont itemIndex="tab1" className="">		


<odin:editgrid property="grid1" autoFill="false" title="联动信息" width="778" height="380">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>
    <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="aae135"/>
    <odin:gridDataCol name="eic029"/>
    <odin:gridDataCol name="eic032"/>
    <odin:gridDataCol name="aac014"/>
    <odin:gridDataCol name="eic026"/>
    <odin:gridDataCol name="aac001" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn header="selectall" gridName="grid1"   dataIndex="check" width="40"  editor="checkbox" edited="true"/>
    <odin:gridColumn  header="姓名" dataIndex="aac003"    width="70"/>
    <odin:gridColumn  header="身份证" dataIndex="aae135"    width="150"/>
    <odin:gridColumn  header="原补贴标准" dataIndex="eic029"    width="80"/>
    <odin:gridColumn  header="现实行发放补贴标准" dataIndex="eic032"    width="80"/>
    <odin:gridColumn  header="职称" dataIndex="aac014"    width="80"/>
    <odin:gridColumn  header="职务" dataIndex="eic026"    width="80"/>
    <odin:gridColumn  header="aac001" dataIndex="aac001"   hidden="true"  width="70" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>    
        {
	        data:[]       
	    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:tabCont>

<odin:tabCont itemIndex="tab2" className="">		
<odin:toolBar property="myToolBar1">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	
<odin:editgrid property="grid2" topBarId="myToolBar1"  width="790" height="400"  autoFill="false"   sm="row" title="" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac003" />
	  <odin:gridDataCol name="aae135" />
	  <odin:gridDataCol name="eic029"/>
    <odin:gridDataCol name="eic032"/>
    <odin:gridDataCol name="aac014"/>
    <odin:gridDataCol name="eic026"/>
	<odin:gridDataCol name="cw"  isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridColumn   id="yes" header="名字" width="70" dataIndex="aac003"   edited="false"/>
	<odin:gridColumn   header="身份证" width="140" dataIndex="aae135"  edited="false" />
	 <odin:gridColumn  header="原补贴标准" dataIndex="eic029"    width="80"/>
    <odin:gridColumn  header="现实行发放补贴标准" dataIndex="eic032"    width="80"/>
    <odin:gridColumn  header="职称" dataIndex="aac014"    width="80"/>
    <odin:gridColumn  header="职务" dataIndex="eic026"    width="80"/>
	<odin:gridColumn   header="错误信息" width="120" dataIndex="cw" isLast="true"  />
	</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>	
</odin:tabCont>

</odin:tab>		
</odin:form>	
<script>
	Ext.onReady(function(){
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

