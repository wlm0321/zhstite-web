<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>家庭成员信息登记</title>
<odin:head/>
<script type="text/javascript" src="Declare.js"></script>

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
		   	   导入的EXECl的列名称分别为： <姓名><身份证><政治面貌><文化程度><健康状况><常年居住地><邮编><联系电话><所在村社区><人事档案存放><特长技能或兴趣爱好><档案存放部门><退休后目前发挥><特殊人员情况>。<br><br>其中<姓名><身份证><常年居住地><联系电话><所在镇街道><所在村社区><户籍地址>为必填项
		   </table>
		</odin:groupBox>
	</td>

<tr>
	<td>
	   <odin:groupBox title="具体相说明" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
	<odin:select  property="aaa100" label="代码项" data="['IFA001', '政治面貌'],['IFA002', '文化程度'],['IFA003', '健康状况'],['IFA004', '人事档案存放'],['IFA007', '退休后目前发挥作用'],['IFA008', '特殊人员情况'],['EAB009', '镇街道']" onchange="getgrid1();" />
	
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


<tr>
	<td>
	   <odin:groupBox title="村说明" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		<odin:select property="eab009" label="所在镇街道" codeType="EAB009" filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,109,201,202,201,203,204,40,50)" onchange="getgrid2();" />
		
		<odin:gridSelectColJs name="aaa103" codeType="AAA103"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa102" codeType="AAA102"></odin:gridSelectColJs>
		
		<odin:editgrid property="grid2" title="当年信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="300" pageSize="300" autoFill="false">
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

