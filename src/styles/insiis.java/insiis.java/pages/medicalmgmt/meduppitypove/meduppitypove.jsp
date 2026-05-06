<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>医疗费用自负证明</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="meduppitypove.js"></script>

<script type="text/javascript" src="saveStub.js"></script>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:toolBar property="floatToolBar"  applyTo="floatToolDiv">
<odin:fill/>
<odin:buttonForToolBar text="打印(<U>S</U>)" handler="save1" iconCls="iconToolBarBtnSave"/>  
<odin:buttonForToolBar text="查询(<U>S</U>)" handler="onQuery" iconCls="iconToolBarBtnQuery"/>
<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
 <br><br>
<odin:groupBox title="输入查询条件">
<table border="0" id="mytab2" align="center" width="98%"  cellpadding="0" cellspacing="0">
	<tr>
		<tags:BasicPeopleInfoSimple />
		<odin:textEdit property="aae001" label="年度" required="true"  size="10" onchange="getekc094()"></odin:textEdit>
		<odin:textEdit property="ekc094_1" label=" 医疗费用自负段" size="11" />
		<td nowrap>—</td>
		<odin:textEdit property="ekc094_2"   size="11" />
		<odin:hidden property="aac003"/>
		<odin:hidden property="aae135"/>
	</tr>
	<tr>
		<td colspan="12">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
				<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="345" inputWidth="100" selectFailure="orgSearch" />
				<odin:select property="ekc206" label="打印状态" codeType="EKC206" value="0" editor="false" ></odin:select>
				</tr>
			</table>	
		</td>     
	</tr>
</table>
</odin:groupBox>

	<odin:toolBar property="myToolBar1">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo" isLast="true" ></odin:buttonForToolBar>
	</odin:toolBar>
	<odin:editgrid property="grid1"   topBarId="myToolBar1"    bbarId="pagetoolbar"   title="医疗机构列表"   width="768" height="350"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="check"/>
		<odin:gridDataCol name="ekc206"/>
		<odin:gridDataCol name="aaz193"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aab004"   />
		<odin:gridDataCol name="aac001"   />
		<odin:gridDataCol name="eac001"   />
		<odin:gridDataCol name="aae135"   />
		<odin:gridDataCol name="ekc094"   />
		<odin:gridDataCol name="aaz107" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
		<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
		<odin:gridColumn  header="打印状态"       dataIndex="ekc206"   width="80"/>                                                                                    																																														   
		<odin:gridColumn  header="姓名"           dataIndex="aac003"   width="80"/>                                                                                      																																														
		<odin:gridColumn  header="社保编码"       dataIndex="eac001"   width="100"/>                                                                              																																														                                                                                                                                           																																														
		<odin:gridColumn  header="身份证号"       dataIndex="aae135"   width="150"/>                                                                                   																																														
		<odin:gridColumn  header="单位名称"       dataIndex="aab004"   width="200"/>                                                                              																																														
		<odin:gridColumn  header="XXX"            dataIndex="aaz193" hidden="true"   width="150"/>                                                                    																																														                                                                                                                                           																																														
		<odin:gridColumn  header="年自负医疗费用" dataIndex="ekc094"   width="150"/>               
    	<odin:gridColumn  header="11" dataIndex="aaz107" hidden="true"  isLast="true" width="150"/>
	</odin:gridColumnModel>	
		<odin:gridJsonData>
				{data:[]}
		</odin:gridJsonData>		
	</odin:editgrid>
</odin:base>
<script>
	Ext.onReady(function(){
		document.all. aae001.value= SysParam.sysdate.format('Y')-1;
		getekc094();
	});
	
	function getekc094(){
		var params = {};
		  	params.querySQL = 
					"select (eaa023*12/10) ekc094 \n" +
					"\n" + 
					"\n" + 
					"\n" + 
					"\n" + 
					" from aa02 where eaa022='95'\n" + 
					"and eaz072 in (select max(eaz072) from aa02 where eaa022='95' and eaa021<='"+document.all.aae001.value+"01"+"' ) " ;
		    params.sqlType = "SQL";
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
	    if(data!=null&&data.length>0){
	    	selectData = new Array(data.length);
	    	document.all.ekc094_1.value=data[0].ekc094;
		}	
	}
</script>
</body>
</html>
<tags:SysParam/>

