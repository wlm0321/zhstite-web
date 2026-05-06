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
<script type="text/javascript" src="tasktodo.js"></script>
<script type="text/javascript" src="downjyStub.js"></script>
<script type="text/javascript" src="getaac001Stub.js"></script>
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
		            <odin:select property="jyhaaa"  label="指令" codeType="CMD"  filter=" aaa105 ='3' " />
		            <odin:textEdit property="projid"   label="统一办件编码" width="150"/>
		            <odin:textEdit property="sfzhm"   label="身份证" width="150"/>
		            <odin:select property="aab301"  label="统筹区" width="90" codeType="AAB301"  filter=" aaa105 ='330400' " />
		         </td>
		      </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
 </table>
 <odin:gridSelectColJs name="cmd" codeType="CMD" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:editgrid property="tasktable" title="待办事项信息" width="784" height="400" topBarId="myToolBar1" bbarId="pagetoolbar" pageSize="200" autoFill="false" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="id"/>
  <odin:gridDataCol name="cmd"/>
  <odin:gridDataCol name="projid"/>   
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="aab301" />
  <odin:gridDataCol name="aaz308" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="projida" />
  <odin:gridDataCol name="nump" isLast="true"/>  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="统筹区" width="60" dataIndex="aab301"  editor="select"   edited="false" />
  <odin:gridColumn  header="任务流水号"  width="80" dataIndex="id" editor="text"  edited="false" hidden="true" />
  <odin:gridColumn  header="事项名称" width="140" dataIndex="cmd"   editor="select" codeType="CMD" edited="false" />
  <odin:gridColumn  header="姓名" width="60" dataIndex="aac003"  editor="text"  edited="false" />
  <odin:gridColumn  header="身份证号" width="140" dataIndex="aae135"  editor="text"  edited="true" />
  <odin:gridColumn  header="统一办件编码" width="150" dataIndex="projid"  editor="text"  edited="true" />
  <odin:gridColumn  header="任务调度日期" width="130" dataIndex="aae036" hidden="false"  editor="text"   edited="false" />
  <odin:gridColumn  header="序号" width="60" dataIndex="aaz308"  editor="text" hidden="true"  edited="false" />
   <odin:gridColumn  header="申报材料" width="60" dataIndex="projida" renderer="openToStop" />   
  <odin:gridColumn  header="材料" width="60" dataIndex="nump" edited="false" renderer="tiaozhuan" isLast="true" hidden="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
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

