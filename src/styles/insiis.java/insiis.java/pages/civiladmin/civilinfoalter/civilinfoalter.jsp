<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="civilinfoalter.js"></script>
<script type="text/javascript" src="getPersonCivilInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/civiladmin/civilinfoalter/SaveAction.do?method=save" method="post">
<tags:BasicMedNewInfo  onPersonSelected="getPersonInfo"/>
        <odin:hidden property="aac001"/>
        <odin:hidden property="akc021"/>
		<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:editgrid property="grid1" width="768" height="440" autoFill="false" title="人员民政待遇信息">
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="ekz004"/>
		  <odin:gridDataCol name="aac001"/>
		  <odin:gridDataCol name="aac003"/>  
		  <odin:gridDataCol name="aae135"/> 
		  <odin:gridDataCol name="aae030"/> 
		  <odin:gridDataCol name="aae031"/> 
		  <odin:gridDataCol name="eae020"/>
		  <odin:gridDataCol name="akc021" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		  <odin:gridColumn header="选择" width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="待遇申请ID" dataIndex="ekz004" hidden="true"/>
		  <odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="姓名"   dataIndex="aac003" width="65"/>
		  <odin:gridColumn  header="身份证" dataIndex="aae135" edited="false" width="100"/>
		  <odin:gridColumn  header="待遇开始日期"  dataIndex="aae030" width="80" editor="text" edited="true"/>
		  <odin:gridColumn  header="待遇享受标记"  dataIndex="aae100" width="50" editor="select" codeType="AAE100" filter=" aaa102 in ('1','2')" edited="true"/>
		  <odin:gridColumn  header="待遇类别" dataIndex="eae020" editor="select"  codeType="EAE020" filter="aaa102 in ('61','62')" width="120" edited="true"/>
		  <odin:gridColumn  header="医疗人员类别"  dataIndex="akc021"   editor="select" width="120" filter="aaa102>50 and aaa102<67" codeType="AKC021" edited="true" isLast="true"/>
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

