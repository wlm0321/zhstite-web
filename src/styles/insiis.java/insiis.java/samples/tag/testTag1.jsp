<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="gbk"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<link rel="stylesheet" type="text/css" href="<%=ctxpath%>/basejs/ext/resources/css/ext-all.css"/>
<!-- GC --> <!-- LIBS -->
<script type="text/javascript" src="<%=ctxpath%>/basejs/ext/adapter/ext/ext-base.js"></script>
<!-- ENDLIBS -->
<script type="text/javascript" src="<%=ctxpath%>/basejs/ext/ext-all.js"></script>
<script type="text/javascript" src="<%=ctxpath%>/basejs/ext/build/locale/ext-lang-zh_CN.js"></script>
<link rel="stylesheet" type="text/css" href="<%=ctxpath%>/basejs/ext/examples/form/forms.css"/>

<html>

<meta http-equiv="Content-Type" content="text/html; charset=gbk">
<sicp3:body>
<odin:base>	
	<sicp3:title title="单位信息登记" />
	<sicp3:form action="/commonbusiness/corpinfo/corpregister/CorpRegisterAction.do?method=add">
		<table class="tableInput">
			<sicp3:editorlayout />
			<tr>
				<sicp3:texteditor property="aab001" label="单位编码" disable="true" />
				<odin:labeltext property="aab004" label="单位名称" size="30"></epsoft:labeltext>	
				<!--sicp3:texteditor property="aab004" label="单位名称" required="true"
					colspan="3" maxlength="50" /-->
			</tr>

			<tr>
				<sicp3:texteditor property="aab003" label="组织机构代码" required="true"
					maxlength="15"  value=""/>
				<sicp3:codeselecteditor property="aab019" label="单位类型"
					required="true" />
				<sicp3:codeselecteditor property="aab020" label="经济类型"
					required="true" />
			</tr>
			<tr>
				<sicp3:codeselecteditor property="aab021" label="隶属关系"
					required="false" />
				<sicp3:codeselecteditor property="aab022" label="行业代码"
					required="true" />
				<sicp3:codeselecteditor property="aab023" label="主管部门"
					required="false" />
			</tr>
			<tr>
				<sicp3:texteditor property="aab005" label="单位电话" maxlength="20" />
				<sicp3:texteditor property="aae007" label="邮政编码" mask="######" />
			</tr>
			<tr>
				<sicp3:texteditor property="aae006" label="单位地址" maxlength="50"
					colspan="5" />
			</tr>
			<tr>
				<sicp3:texteditor property="aab013" label="法人姓名" maxlength="20" />
				<sicp3:texteditor property="aab014" label="法人身份证号码" mask="card" />
				<sicp3:texteditor property="aab015" label="法人电话" maxlength="20" />
			</tr>
			<tr>
				<sicp3:codeselecteditor property="aab006" label="工商登记执照种类" />
				<sicp3:texteditor property="aab007" label="工商登记执照号码" colspan="2"
					maxlength="20" />
			</tr>
			<tr>
				<sicp3:texteditor property="aab008" label="工商登记发照日期" mask="date" />
				<td>工商登记有效期限</td>
				<td><sicp3:text property="aab007" mask="nnn"
					style="width:108px" disable="false" />年</td>
			</tr>
			<tr>
				<sicp3:texteditor property="sjbm" label="上级机构编码" maxlength="20" />
				<sicp3:textbuttoneditor property="sjjg" label="上级机构名称"
					buttonwidthpercent="93" colspan="3"
					onRbuttonclick="selectcorp('/CorpInfoCommonQueryAction.do','50','35')" />
			</tr>
		</table>
		<sicp3:buttons>
			<tr>
				<td><sicp3:button value="保 存"
					onclick="save()" /> <sicp3:button
					value="重 置" onclick="resetForm(document.forms[0])" /></td>
			</tr>
		</sicp3:buttons>
	</sicp3:form>
	<sicp3:errors />
</epsoft:base>		
</sicp3:body>
</html>

