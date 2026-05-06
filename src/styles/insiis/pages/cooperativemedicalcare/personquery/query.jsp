<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员综合查询</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>

<script type="text/javascript" src="query.js"></script>
<script type="text/javascript" src="getBasicInformationStub.js"></script>
<script type="text/javascript" src="getInsureCollectInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
<!--	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	-->
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/singleinsured/SaveAction.do?method=save" method="post">


<odin:groupBox title="基本信息">
		<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			  <tr>
			  		<odin:textEdit property="eaz088" label="户号" ></odin:textEdit>
			  		 <odin:textEdit property="eac138" label="户主姓名"/>		    
					 <odin:textEdit property="eac137" label="户主身份证号码"/>	
			  </tr>
			  <tr>
			  		<odin:textEdit property="aac003" label="姓名" readonly="true" ></odin:textEdit>
			  		<odin:textEdit property="aae135" label="身份证" readonly="true" ></odin:textEdit>
			  		<odin:select property="aaa156" label="与户主关系" codeType="AAA156" ></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac133" label="低保类型" codeType="EAC133" readonly="true"></odin:select>
			  		<odin:select property="eac134" label="残疾人" codeType="EAC134" readonly="true"></odin:select>
			  		<odin:select property="eac135" label="优抚" codeType="EAC135" readonly="true"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac166" label="计生特殊家庭" codeType="EAC166" readonly="true"></odin:select>
			  		<odin:select property="hkc326" label="救助对象" codeType="HKC326" readonly="true" onchange="getHkc327"></odin:select>
			  		<odin:select property="hkc327" label="救助具体对象" codeType="HKC327" readonly="true"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac130" label="乡镇/街道" codeType="EAC130"  onchange="getEac131();"></odin:select>
			  		<odin:select property="eac131" label="村/社区" codeType="EAC131" ></odin:select>
			  		<odin:textEdit property="eac132" label="组" ></odin:textEdit>
			  </tr>
			  <tr>
			  		<odin:select property="eaz079" label="户别（户籍）" codeType="EAZ079"></odin:select>
			  		<odin:numberEdit property="aae005" label="电话" ></odin:numberEdit>
			  		<odin:textEdit property="eac149" label="市民卡卡号" ></odin:textEdit>
			  </tr>
			  <tr>
			  		<odin:textEdit property="aae006" label="地址" colspan="4" size=""></odin:textEdit>
			  </tr>
			  <tr>
			  		<odin:textEdit property="aae013" label="备注" colspan="4" size=""></odin:textEdit>
			  </tr>
		</table>
</odin:groupBox>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac050" codeType="AAC050" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae160" codeType="AAE160" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac040" codeType="EAC040" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>

<!--<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> -->
<!--		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs> -->
<!--		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> -->
<!--		<odin:gridSelectColJs name="eic030" codeType="eic030" ></odin:gridSelectColJs> -->
<!--		<odin:gridSelectColJs name="eic031" codeType="eic031" ></odin:gridSelectColJs> -->
<!--		<odin:gridSelectColJs name="aae011" codeType="aae011" ></odin:gridSelectColJs> -->
<!--		-->
<!--		<odin:gridSelectColJs name="eac136" codeType="EAC136" ></odin:gridSelectColJs> -->
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator/>
<!-- 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar>-->
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="统计(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
		</odin:toolBar>
		
		<odin:editgrid property="list"  title="缴费信息"  pageSize="1" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
			     <odin:gridDataCol name="year"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aaz223"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>	    	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae017"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="grje" type="float"/>
	  	<odin:gridDataCol name="bzdje" type="float"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	    <odin:gridDataCol name="aaz289"/>
	    <odin:gridDataCol name="aaa121"/>
	  	<odin:gridDataCol name="aae029"/>
	  	<odin:gridDataCol name="aab001" type="string"/>
        <odin:gridDataCol name="aab004"/>  
	  	<odin:gridDataCol name="aae079" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
		<odin:gridColumn id="yes" header="应缴id" dataIndex="aaz223" width="60" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="60"/>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="60" edited="false" renderer="changeToUrl3"/>	  	
        <odin:gridColumn  header="单位名称" dataIndex="aab004" width="120" edited="false"/>
		<odin:gridColumn  header="特殊属性" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" width="60"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60"/>
		<odin:gridColumn  header="业务期" dataIndex="aae002" edited="false" width="50"/>
		<odin:gridColumn  header="人员缴费基数" dataIndex="aic020" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="60" codeType="AAA115" editor="select" edited="false"/>
	  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="50" codeType="EAC002" editor="select" edited="false" width="80"/>		
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="60" editor="select" codeType="AAE078" edited="false"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="80" />
	  	<odin:gridColumn  header="核销标志" dataIndex="aae017" width="80" editor="select" codeType="AAE017" edited="false" hidden="true"/>
        <odin:gridColumn  header="应缴总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
        <odin:gridColumn  header="个人账户总金额(3%补贴)" dataIndex="grje" countType="sum" summaryRenderer="odin.defaultSumRender" width="90"/>
        <odin:gridColumn  header="被征地专户金额" dataIndex="bzdje" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
	  	<odin:gridColumn  header="单位应缴金额(5%补贴)" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="90"/>
	  	<odin:gridColumn  header="单位应缴划账金额(缴费年限补贴)" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额(缴费补贴)" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/> 	
	  	<odin:gridColumn  header="财政应拨款划账户金额" dataIndex="aae025" countType="sum" summaryRenderer="odin.defaultSumRender" width="140"/>
	  	<odin:gridColumn  header="个人账户应缴统筹金额" dataIndex="aae026" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/> 	
	    <odin:gridColumn  header="缴费档次" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
	      <odin:gridColumn  header="业务类型" width="100" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false"/>
	  	<odin:gridColumn  header="个人账户应缴筹划账金额" dataIndex="aae027" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="140" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:editgrid>

</odin:form>
<script>

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

