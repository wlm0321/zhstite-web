<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="UnitsMedicalAccountQuery.js"></script>
<script type="text/javascript" src="getMedicalAccountQueryStub.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall" isLast="true" />	
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/alertretire/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			  <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>
			 <tr>
				    <odin:dateEdit property="aae001" label="年份" format="Y"  readonly="false"  />
				   </tr>		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>

	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
	</odin:toolBar>	
<odin:gridSelectColJs name="akc021" codeType="AKC021"  ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004"  ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020"  ></odin:gridSelectColJs>
<odin:editgrid property="ac58" title="账户信息" topBarId="myToolBar1" width="784" height="400"  autoFill="false">
<odin:gridJsonDataModel>
    <odin:gridDataCol name="aac003" />
						<odin:gridDataCol name="akc021" />
						<odin:gridDataCol name="aac004" />
					  	<odin:gridDataCol name="eac001"/>
					  	<odin:gridDataCol name="aae135"/>
					  	<odin:gridDataCol name="ekb029"/>
					  	<odin:gridDataCol name="ljhrje"/>
					  	<odin:gridDataCol name="ekb028"/>
					  	<odin:gridDataCol name="eke132"/>
					  	<odin:gridDataCol name="ljsyje"/>
					  	<odin:gridDataCol name="ekb030"/>
					  	<odin:gridDataCol name="bnzhye"/>
					  	<odin:gridDataCol name="lnzhye"/>
					  	<odin:gridDataCol name="zhyehj" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
   <odin:gridColumn  header="姓名" dataIndex="aac003"  width="50"/>
						<odin:gridColumn  header="人员类别" dataIndex="akc021" width="80" editor="select" codeType="AKC021" edited="false"/>
						<odin:gridColumn  header="性别" dataIndex="aac004" width="40"  editor="select" codeType="AAC004" edited="false"/>
						<odin:gridColumn  header="保险号" dataIndex="eac001"  width="80"/>
						<odin:gridColumn  header="身份证" dataIndex="aae135"  width="130"/>
						<odin:gridColumn  header="期初余额" dataIndex="ekb029"  width="60"/>
					    <odin:gridColumn  header="累计划入" dataIndex="ljhrje"  width="60"/>
						<odin:gridColumn  header="本年划入" dataIndex="ekb028"  width="60"/>
						<odin:gridColumn  header="本年清退" dataIndex="eke132"  width="60"/>
						<odin:gridColumn  header="累计使用" dataIndex="ljsyje"  width="60"/>	
						<odin:gridColumn  header="本年使用" dataIndex="ekb030"      width="60"/>
						<odin:gridColumn  header="本年余额" dataIndex="bnzhye"      width="60"/>
						<odin:gridColumn  header="历年余额" dataIndex="lnzhye"       width="60"/>
	                    <odin:gridColumn  header="余额合计" dataIndex="zhyehj"    width="60" isLast="true"/>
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
	time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

