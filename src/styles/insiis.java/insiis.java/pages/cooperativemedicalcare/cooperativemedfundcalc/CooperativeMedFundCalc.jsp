<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>缴费核定</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="CooperativeMedFundCalc.js"></script>
<script type="text/javascript" src="loadInsureInfoStub.js"></script>
<script type="text/javascript" src="getMoneyByAaz289Stub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/cooperativemedfundcalc/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="计算" handler="js" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="确定(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

	<odin:groupBox title="单位">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="aab004_1" />
				<odin:hidden property="aab001_1" />
				<odin:hidden property="aaa121"/>
				<odin:hidden property="aaz002"/>
				<odin:hidden property="aac001" value="0"/>
				<tags:BasicCorpInfoSimple selectSuccess="orgSucc" />
			</tr>
			<tr>
					<odin:textEdit property="eac132" label="组" />
					<odin:textEdit property="aae135_2" label="身份证号码" />
					<odin:select property="nd" label="缴费年度" data="['2014','2014'],['2015','2015'],['2016','2016'],['2017','2017'],['2018','2018'],['2019','2019']" onchange="changejflx"></odin:select>
			</tr>
			<tr>
					<td>     </td>
					<td  ><odin:button  handler="query" text="查询"  property="s1"/></td>
			</tr>
		</table>
	</odin:groupBox>
	
	<odin:groupBox title="定位" >
	  <table align="center">  
	   <odin:tabLayOut/> 
	   <tr>
         	<odin:textEdit property="aae135" label="身份证号码"     size="20"  colspan="2" />
         	<odin:textEdit property="aac003" label="姓名"    size="20"   colspan="2" />
         	  <td  ><odin:button  handler="find" text="定位"  property="s1"/></td>
        </tr> 
	   </table>
	   </odin:groupBox>
	   
	   <odin:groupBox title="计算" >
	  <table align="center">  
	   <odin:tabLayOut/> 
	   <tr>
         	<odin:textEdit property="yxzrs" label="已选中人数"   value="0"/>
         	<odin:textEdit property="tsry" label="其中特殊人员人数"   value="0"/>
         	<odin:textEdit property="je" label="总缴费金额"  value="0"/>
        </tr> 
	   </table>
	   </odin:groupBox>
	   
	   
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
<!--	<odin:toolBar property="myToolBar1">-->
<!---->
<!--			<odin:textForToolBar text="11111"></odin:textForToolBar>-->
<!--	</odin:toolBar>-->
	<odin:editgrid property="grid" title="人员" topBarId="myToolBar1" isFirstLoadData="false" autoFill="false"  forceNoScroll="false" width="800" height="360"  >
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check"></odin:gridDataCol>
			<odin:gridDataCol name="aac001"></odin:gridDataCol>
			<odin:gridDataCol name="eac001"></odin:gridDataCol>
			<odin:gridDataCol name="eaz088"></odin:gridDataCol>
			<odin:gridDataCol name="aae135"></odin:gridDataCol>
			<odin:gridDataCol name="aac003"></odin:gridDataCol>
			<odin:gridDataCol name="aaz001"></odin:gridDataCol>
			<odin:gridDataCol name="aaz289"></odin:gridDataCol>
			<odin:gridDataCol name="aaz157"></odin:gridDataCol>
			<odin:gridDataCol name="eac132"></odin:gridDataCol>
			<odin:gridDataCol name="aaz159"></odin:gridDataCol>
			<odin:gridDataCol name="eaa013"  isLast="true"></odin:gridDataCol>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn width="40"></odin:gridRowNumColumn>
			<odin:gridColumn header="selectall" gridName="grid" dataIndex="check"  width="40"  editor="checkbox" renderer="checkChange" edited="true" />
			<odin:gridColumn dataIndex="aac001" hidden="true"></odin:gridColumn>
			<odin:gridColumn dataIndex="eaz088" header="户号" width="120" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac001" header="社保编码" width="100"></odin:gridColumn>
			<odin:gridColumn dataIndex="aae135" header="身份证" width="160" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aac003" header="姓名" width="80"  edited="false" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eac132" header="组" width="60"  editor="number" ></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz001" hidden="true" header="单位ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz157" hidden="true" header="人员保险明细ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz159" hidden="true" header="人员参保ID"></odin:gridColumn>
			<odin:gridColumn dataIndex="aaz289" header="缴费档次" editor="select" edited="false" codeType="AAZ289"  width="80" ></odin:gridColumn>
			<odin:gridColumn dataIndex="eaa013" isLast="true" header="政府补贴"   width="80" ></odin:gridColumn>
			
		</odin:gridColumnModel>
		<odin:gridJsonData>{data:[]}</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
<script>
Ext.onReady(function(){
		odin.setSelectValue("nd",2016);
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

