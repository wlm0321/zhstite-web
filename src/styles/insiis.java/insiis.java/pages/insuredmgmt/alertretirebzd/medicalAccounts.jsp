<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="medicalAccounts.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall" isLast="true" />	
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <身份证>  <姓名> <年度>" >
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       

</table>



	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
<odin:editgrid property="ab02" topBarId="myToolBar1"  width="780" height="250" title="医保账户划入" autoFill="false" >
<odin:gridJsonDataModel>
<odin:gridDataCol name="num"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="aac003"  /> 
	  <odin:gridDataCol name="aae001"  /> 
	  <odin:gridDataCol name="ekb028"  /> 
	  <odin:gridDataCol name="eke132"  /> 
	  <odin:gridDataCol name="eke133"  /> 
	   <odin:gridDataCol name="error"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  	  <odin:gridColumn   header="身份证" width="120" dataIndex="aae135"  edited="false" />
  	  <odin:gridColumn   header="姓名" width="80" dataIndex="aac003"  edited="false" />
  	  <odin:gridColumn   header="年度" width="50" dataIndex="aae001"  edited="false" />
  	  <odin:gridColumn   header="本年划入" width="100" dataIndex="ekb028"  edited="false" />
  	  <odin:gridColumn   header="本年清退" width="100" dataIndex="eke132"  edited="false" />
	  <odin:gridColumn  header="本年总划入" dataIndex="eke133" width="100" />
	   <odin:gridColumn  header="错误信息" dataIndex="error" width="120" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>


<script>
	Ext.onReady(function(){
	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

