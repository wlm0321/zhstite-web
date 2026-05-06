<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>被征地城乡居保高档次登记</title>
<odin:head />

<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="landlessTmpNote.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>


	<odin:form
		action="/com/insigma/siis/local/module/landlessmgmt/landlesstTmpNote/SaveAction.do?method=save"
		method="post">

		<table>
			<tr>
				<td height="26">&nbsp;</td>
			</tr>
		</table>

		<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"
			onPersonCleared="" />

		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:fill />
			<odin:buttonForToolBar text="整改完成" handler="save1"
				iconCls="iconToolBarBtnSave" />
			<odin:fill />
			<odin:buttonForToolBar isLast="true" text="退回" handler="save2"
				iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:hidden property="aac003" />
		<odin:hidden property="aae013_save" />
		<odin:hidden property="aac147" />
		<odin:hidden property="aac001" />
		<odin:hidden property="baz218" />
		<odin:hidden property="aaa027" />
		<odin:hidden property="aab301" />
	<odin:groupBox title="被征地信息">
	<table>
   		<odin:tabLayOut></odin:tabLayOut>
   		<tr>
   		<odin:textEdit property="bab107" label="所属被征地项目" disabled="true"></odin:textEdit>
   		<odin:dateEdit property="bab110" label="征地时间" format="Ymd" disabled="true"></odin:dateEdit>
   		</tr>
<!--   		<tr>-->
<!--   		<odin:textEdit property="bac148" label="征地时年龄" required="true"></odin:textEdit>-->
<!--   		<odin:dateEdit property="aac049" label="首次参保年月"></odin:dateEdit>-->
<!--   		</tr>-->
<!--   		<tr>-->
<!--   		<odin:textEdit property="aab301_bzd" label="所属行政区" />-->
<!--   		<odin:textEdit property="aaf013" label="乡镇街道" ></odin:textEdit>-->
<!--   		</tr>-->
<!--   		<tr>-->
<!--		<odin:textEdit property="aaf030" label="村社区" ></odin:textEdit>-->
<!--   		<odin:dateEdit property="bae332" label="折算/补缴较晚年月"></odin:dateEdit>-->
<!--   		</tr>-->
   		<tr>
   		<odin:select property="bae333" label="是否领取被征地生活保障"
   			data="['0','否'],['1','是']" disabled="true"></odin:select>
   		<odin:select property="bac150" label="被征地划分类型" disabled="true" 
   		data="['A','A类'],['B','B类'],['C','C类'],['D','D类'],['E','E类'],['F','F类'],['G','G类'],['H','H类']"></odin:select>
   		</tr>
<!--   		<tr>-->
<!--   		<odin:textarea property="aae013_bzd" label="备注" rows="4" colspan="8" />-->
<!--   		</tr>-->
   	</table>
	</odin:groupBox>
	
	<odin:gridSelectColJs name="aaa027" codeType="AAA027" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
		<odin:editgrid property="grid"  width="770" height="220" autoFill="true" title="被征地整改备案信息">
			<odin:gridJsonDataModel>
				
				<odin:gridDataCol name="baz218" />
				<odin:gridDataCol name="baz216" />
				<odin:gridDataCol name="rac001" />
				<odin:gridDataCol name="aac147" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="aab301" />
				<odin:gridDataCol name="bac150" />
				<odin:gridDataCol name="modify_time" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="clbz" />
				<odin:gridDataCol name="aae013" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn header="被征地人员备案id" width="120" dataIndex="baz218"
					editor="text" hidden="true" edited="false" />
				<odin:gridColumn header="被征地项目id" width="70" dataIndex="baz216"
					hidden="true" edited="false" />
				<odin:gridColumn header="人员基础id" width="70" dataIndex="rac001"
					editor="text" hidden="true" edited="false" />
				<odin:gridColumn header="证件号码" width="120" dataIndex="aac147"
					editor="false" editor="text" edited="false" />
				<odin:gridColumn header="姓名" width="80" dataIndex="aac003"
					edited="false" />
				<odin:gridColumn header="统筹区编码" dataIndex="aaa027" width="120"
					editor="select" codeType="AAA027" hidden="true" edited="false" />
				<odin:gridColumn header="行政区划代码" width="90" dataIndex="aab301"
					editor="select" codeType="AAB301" edited="false" />
				<odin:gridColumn header="被征地人员划分类型" width="150" dataIndex="bac150"
					edited="false" editor="text" edited="false" />
				<odin:gridColumn header="经办时间" width="150" dataIndex="modify_time" edited="false"
					editor="text" />
				<odin:gridColumn header="人员编号" width="120" dataIndex="aac001"
					edited="false" hidden="true" />
				<odin:gridColumn header="处理标志" width="120" dataIndex="clbz"
					edited="false" hidden="true" />
				<odin:gridColumn header="整改状态" width="120" dataIndex="aae013"
					edited="false" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>{ data:[] }</odin:gridJsonData>
		</odin:editgrid>


	</odin:form>


</odin:base>
</body>
</html>


