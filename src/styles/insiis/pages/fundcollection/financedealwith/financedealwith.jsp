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
<script type="text/javascript" src="financedealwith.js"></script>
<script type="text/javascript" src="findAc38DataStub.js"></script>


<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="发送财务(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/financedealwith/SaveAction.do?method=save" method="post">

<table width="100%">
			<tr>
				<td><odin:groupBox title="人员基本信息">
					<table border="0" id="myform1" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						<tr>
							<odin:select property="aab301" label="所属行政区代码" codeType="AAB301"
								editor="false" onchange="getEab009()" />
							<odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  />
							<odin:select property="eac310" label="221延迟办理标记" codeType="EAC310" editor="false"  value='1'/>
							
						</tr>
						
					</table>
				</odin:groupBox></td>
			</tr>

		</table>


<odin:hidden property="aac001_1" />
<odin:hidden property="eac001" />
<odin:hidden property="aac003" />
<odin:hidden property="aae135" />
<odin:hidden property="aaa121" />
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:editgrid property="ac38" title="221补缴和城乡居保抵抗数据" width="784" height="230"  autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaa121"/>
  <odin:gridDataCol name="aae020"/>
  <odin:gridDataCol name="aae022"/>
  <odin:gridDataCol name="aae002" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="业务类型"  width="150" dataIndex="aaa121" editor="select" codeType="AAA121" edited="false"/>
  <odin:gridColumn  header="统筹或补贴" width="100"  dataIndex="aae020" edited="false"/>
  <odin:gridColumn  header="个人账户" width="100"  dataIndex="aae022" edited="false"/>
  <odin:gridColumn  header="业务期" width="100" dataIndex="aae002" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

</odin:form>
<script>
	Ext.onReady(function(){
		 document.all.aaa121.value='A21003';
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>


