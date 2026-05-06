<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>家庭成员信息登记</title>
<odin:head/>
<script type="text/javascript" src="Declare2.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="导入格式说明" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	   导入的EXECl的列名称分别为： <姓名><身份证><家庭人员姓名><家庭人员身份证><关系><退休或现工作单位><目前状况><健康状况><联系电话><邮编><家庭详细地址>。<br><br>其中<姓名><身份证><家庭人员姓名><家庭人员身份证>为必填项
		   </table>
		</odin:groupBox>
	</td>

<tr>
	<td>
	   <odin:groupBox title="具体相说明" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
	<odin:select  property="aaa100" label="代码项" data="['AAA156', '关系'],['IFA012', '目前状况']" onchange="getgrid1();" />
	
		<odin:gridSelectColJs name="aaa103" codeType="AAA103"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa102" codeType="AAA102"></odin:gridSelectColJs>
		
		<odin:editgrid property="grid1" title="当年信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="300" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">

		  <odin:gridDataCol name="aaa103" />
		  <odin:gridDataCol name="aaa102" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn /> 
		  <odin:gridColumn  header="代码名称"  dataIndex="aaa103"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="代码值"  dataIndex="aaa102"  editor="text" edited="false" width="120" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	</table>
	</odin:groupBox>
	</td>
</tr>
</table>
</odin:base>

<script>
	Ext.onReady(function(){
	});
</script>
</body>
</html>

