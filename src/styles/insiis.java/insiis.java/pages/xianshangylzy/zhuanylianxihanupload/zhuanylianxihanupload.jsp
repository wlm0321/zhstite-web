<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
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
	<script type="text/javascript" src="uploadjyStub.js"></script>
	<script type="text/javascript" src="zhuanylianxihanupload.js"></script>
	<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar isLast="true" text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	</odin:toolBar>
	<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
	</table>
	<table width="100%" >     
	<tr>
		<td>
			<odin:groupBox title="查询信息"> 
			   <table>
			      <tr>
			         <td>
			            <odin:textEdit property="qlsxbh"   label="权利事项" width="150"/>
			            <odin:textEdit property="aae135"   label="身份证" width="150"/>
			            <odin:textEdit property="aac003"   label="姓名" width="150"/>
			         </td>
			      </tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>
	</table>
	<odin:gridSelectColJs name="jyh" codeType="CMD" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
	<odin:editgrid property="uploadtable" title="任务上传信息" width="784" height="400"  autoFill="true" url="/common/pageQueryAction.do?method=query" >
		<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="aab301" />
		  <odin:gridDataCol name="aac003" />
		  <odin:gridDataCol name="aaz308"/>
		  <odin:gridDataCol name="jyh"/>
		  <odin:gridDataCol name="aga001"/>   
		  <odin:gridDataCol name="bz" />
		  <odin:gridDataCol name="nump" isLast="true"/>  
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="选择"  dataIndex="check"   editor="checkbox" width="40" edited="true"  />
		  <odin:gridColumn  header="统筹区" width="60" dataIndex="aab301"  editor="select"   edited="false" />
		  <odin:gridColumn  header="任务流水号"  width="80" dataIndex="aaz308" editor="text"  edited="false" hidden="true" />
		  <odin:gridColumn  header="指令编号（交易号）" width="140" dataIndex="jyh" codeType="CMD" editor="select" edited="false" />
		  <odin:gridColumn  header="姓名" width="60" dataIndex="aac003"  editor="text"  edited="false" />
		  <odin:gridColumn  header="权利事项流水号" width="150" dataIndex="aga001"  editor="text"  edited="false" />
		  <odin:gridColumn  header="步骤" width="80" dataIndex="bz"  editor="text"   edited="false" hidden="true"/>
		  <odin:gridColumn  header="上传" width="80" dataIndex="nump" edited="false" renderer="opsenoToRollbackUrl" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>{data:[]}</odin:gridJsonData>			
	</odin:editgrid>
	
	<script>
		Ext.onReady(function(){ 
		    query();	    
		});
	</script>
	
	</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

