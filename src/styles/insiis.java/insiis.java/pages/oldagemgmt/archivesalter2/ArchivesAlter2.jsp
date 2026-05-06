<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>

<html>
<script type="text/javascript" src="OldAgeArchivesAlter.js"></script>
<script type="text/javascript" src="retrieveOldAgeArchiveStub.js"></script>
<script type="text/javascript" src="searchaae010Stub.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>企业人员信息变更</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
   
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/archivesalter2/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="retrieveOldAgeArchiveInfo"/>
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>                                         
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table width="98%" align="center" >  
<tr>
	<td>
	   <odin:groupBox title="支付信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   			<odin:select property="YHLX" codeType="YHLX" label="&nbsp&nbsp&nbsp发放银行选择" value="1003" data="['1001','社会保障卡银行帐户'],['1002','市民卡绑定银行帐户'],['1003','自定义帐户']" onchange="getYHLX()" />
		   		</tr>
				<tr>
				 	<odin:select property="aae008" codeType="aae008" label="委托发放银行" size="24" filter="aaa102 in ('1000','2020','3000','4000','5000','6000','7000','9300')"/>
			   	 	<odin:textEdit property="aae010" label="银行账号" />
			   	 	<odin:textEdit property="eaz049" label="异地开户银行"/>
			   	</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>    
<tr>
	<td>
	   <odin:groupBox title="非关键信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>		   
			   <tr> 
			   		<odin:select property="eab009" label="所属镇/街道" codeType="EAB009"   filter=" aaa102 not in (100,101,102,103,104,105,106,107,108,201,202,201,203,204)" size="23" onchange="eab009Change"/>
			   		<odin:select property="eab030" label="所属社区" codeType="EAB030" size="23"/>
			   		<td></td><td></td>
			   </tr>
			   <tr>			   	 
			   		<odin:textEdit property="aae006" label="家庭地址" />
			   		<odin:textEdit property="aae007" label="邮政编码" />
			        <odin:textEdit property="aae005" label="联系电话" />			   	 		   	 		
			   </tr>
			   <tr>
			   	 	<odin:textEdit property="aae013" label="备注" colspan="5" size="76"/>
			   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
		<div style="color:red;font-size:12">&nbsp; * 注意: 修改“关键信息”需取得相应权限！</div>
	</td>
</tr>

<tr>
<td>
<odin:groupBox>
<table width="98%" >
		<tr>
				
			<odin:textEdit property="eic021" label="修改原因"  colspan="6"  size="100"/>
				
		</tr>
</table>
</odin:groupBox>
</td>
</tr>

<odin:hidden property="aaa005"/>
<odin:hidden property="aaz001s"/>
<odin:hidden property="aab001s"/>
<odin:hidden property="aab004s"/>
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz001"/>
<odin:hidden property="eae007"/>




<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->
<odin:hidden property="eac001"/><!-- 性别 -->

</table>
</odin:form>
</odin:base>
</body>
</html>

