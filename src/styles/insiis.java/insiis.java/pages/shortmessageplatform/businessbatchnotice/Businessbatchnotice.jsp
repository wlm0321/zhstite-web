<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
 
<script type="text/javascript" src="Businessbatchnotice.js"></script>
<script type="text/javascript" src="checkBatchNoticeStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/shortmessageplatform/businessbatchnotice/SaveAction.do?method=save" method="post">
<table width="100%">
      
        <tr valign="top">
            <td>
               <div id="div_ab02"></div>
            </td>
        </tr>      
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <社保编码><姓名> <身份证> <手机号码>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				     <td></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>

<table width="100%" >
      
        <tr valign="top">
            <td>
               <div id="div_ab02"></div>
            </td>
        </tr>      
       <tr align="left">
            <odin:textEdit property="blywny" label="办理业务年月：" required="true"
								value="200903" colspan="2" />
       </tr>       
</table>

<odin:editgrid property="ac01"  title="人员批量导入列表" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />   
  <odin:gridDataCol name="aac156" />   
 
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ac01"  dataIndex="check" width="50" editor="checkbox" edited="false"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="社保编码" dataIndex="eac001" width="150"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="手机号码" dataIndex="aac156" width="150"/>
  
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>


</odin:form>

</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

