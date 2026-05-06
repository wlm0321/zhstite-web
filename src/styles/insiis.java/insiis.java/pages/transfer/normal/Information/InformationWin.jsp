<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
  
<script type="text/javascript" src="checkIc03Stub.js"></script>
<script type="text/javascript" src="InformationTableUp.js"></script>
<script type="text/javascript" src="seleInfoStub.js"></script>
<script type="text/javascript" src="seleInfo2Stub.js"></script>
<script type="text/javascript" src="calculatertOldAgeAccountStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table> 
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="select1" onPersonCleared=""/>

<odin:groupBox title="接续信息（时间格式为6位年份4位月份2位）">
<table>
	<tr>
		<odin:select property="aab301" label="转出地行政区划代码" readonly="true" value="330499" codeType="AAA027"></odin:select>
		<odin:textEdit property="aae270" label="联系函编号" readonly="true"></odin:textEdit>
		<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>		
	</tr>
	<tr>
		<odin:select property="aab299" label="转入地行政区划代码" readonly="true" readonly="true"  codeType="AAA027"></odin:select>
		<odin:textEdit property="aae405" label="信息表编号" readonly="true"></odin:textEdit>
		<odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"></odin:select>
	</tr>
	<tr>
		<odin:textEdit property="aab305" label="首次参保地缴费时间" value="199601" required="true"></odin:textEdit>
		<odin:textEdit property="aac002" label="社会保障号" readonly="true"></odin:textEdit>		
		<odin:textEdit property="aac010" label="户籍地址" required="true"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aic082" label="转当年个人账户本金" readonly="true"></odin:textEdit>		
		<odin:select property="aae140" label="险种类型" readonly="true" codeType="AAE140" value="10"></odin:select>
		<odin:select property="aic113" label="转移制度方向" codeType="AIC113" value="1" required="true"></odin:select>
		 
	</tr>
	<tr>
		<odin:textEdit property="aad019" label="基金划转银行票据号"></odin:textEdit>			
		<odin:select property="aae173" label="转移类型" value="1" codeType="AAE173" required="true"></odin:select>
		<odin:select property="aae473" label="转移账户类别" value="1" codeType="AAE473"  required="true" onchange="setValue"></odin:select>		
	</tr>
	<tr>
		<odin:textEdit property="aae030" label="在本地缴费起始时间" required="true"></odin:textEdit>		
		<odin:select property="aac028" label="农民工标识" codeType="AAC028" required="true"></odin:select>
		<odin:textEdit property="aac049" label="首次缴费时间" required="true"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aae031" label="在本地缴费终止时间" required="true"></odin:textEdit>
		<odin:textEdit property="aac001" label="个人编号" readonly="true"></odin:textEdit>
		<odin:textEdit property="aac032" label="建立账户时间" required="true"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aae201" label="在本地实际缴费月数" readonly="true" ></odin:textEdit>
		<odin:dateEdit property="aae035f" label="转移日期" format="Y-m-d" required="true" onchange="changeaae035()"></odin:dateEdit>
		<odin:hidden property="aae035"/>		
		<odin:textEdit property="aac007" label="参加工作时间"></odin:textEdit>	
	</tr>
	<tr>	
		<odin:textEdit property="aic093" label="1998年前个人累计额" readonly="true"></odin:textEdit>		
		<odin:textEdit property="aab004" label="转出单位名" required="true"></odin:textEdit>
		<odin:textEdit property="aic083" label="个人基金转移额" readonly="true"></odin:textEdit>
	</tr>
	<tr>
		<odin:textEdit property="aic089" label="1998到上年末累计额" readonly="true"></odin:textEdit>
		<odin:dateEdit property="aac006f" label="出身日期" required="true" onchange="changeaac006()"></odin:dateEdit>		
		<odin:hidden property="aac006"/>
		<odin:textEdit property="aic084" label="统筹基金转移额" readonly="true"></odin:textEdit>	
	</tr>
	<tr>		
		<odin:textEdit property="aic102" label="转移基金总额" readonly="true"></odin:textEdit>
		<odin:select property="lxhlx" label="联系函类型" value='T01021' data="['T01021','转移接续信息'],['T04031','临时缴费转移信息'],['T05021','转入地转移信息']" onchange="setgrid2" required="true"></odin:select>
		<odin:dateEdit property="aae036f" label="经办时间" format="Ymd"onchange="changeaae036()"></odin:dateEdit>
		<odin:hidden property="aae036"/>		
	</tr>
	<tr>
		<odin:select property="eac071"  label="转移区域" value='3' codeType="EAC071" filter="aaa102>=2 and aaa102<=3" required="true" onchange="jiexi()"/>	
		<odin:select property="aae160"  label="变动原因"  value='60' required="true" codeType="AAE160"  editor="false"  filter="(aaa102 in('60','62'))" />		
		<odin:textEdit property="aae011" label="经办人" required="true"></odin:textEdit>	
	</tr> 
	<tr>	
		<odin:textarea property="aae013" label="备注" required="true"></odin:textarea>
		<odin:hidden property="baowen"/>
		<odin:hidden property="aaz341b"/>
		<odin:hidden property="num"/>
		<odin:hidden property="eac001"/>
		<odin:hidden property="aic079"/>		
	</tr>
	</table>
</odin:groupBox>
<odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
				<!--<odin:buttonForToolBar text="计算累计" handler="countAAE382" ></odin:buttonForToolBar>
				<odin:buttonForToolBar text="计算" handler="setValue" ></odin:buttonForToolBar>	
				-->
				<odin:buttonForToolBar text="增加一栏" handler="doAdd" ></odin:buttonForToolBar>
							
		 		<odin:buttonForToolBar text="全选" handler="seleAll" isLast="true"  ></odin:buttonForToolBar> 				
</odin:toolBar>
<odin:editgrid property="list1" title="查询结果" autoFill="false"  topBarId="myToolBar"
			width="790" height="470" pageSize="50" >
	<odin:gridJsonDataModel>
	<odin:gridDataCol name="aaz341f" />
	<odin:gridDataCol name="aac001f" />
	<odin:gridDataCol name="aab301f" />
	<odin:gridDataCol name="aab299f" />
	<odin:gridDataCol name="aab300f" />
	<odin:gridDataCol name="aae001f" />
	<odin:gridDataCol name="aae041f" />
	<odin:gridDataCol name="aae042f" />
	<odin:gridDataCol name="aae202f" />
	<odin:gridDataCol name="aae180f" />
	<odin:gridDataCol name="aaa042f" />
	<odin:gridDataCol name="aaa043f" />
	<odin:gridDataCol name="aaa041f" />
	<odin:gridDataCol name="aae381f" />
	<odin:gridDataCol name="aae264f" />
	<odin:gridDataCol name="aae269f" />
	<odin:gridDataCol name="aae265f" />
	<odin:gridDataCol name="aae382f" />
	<odin:gridDataCol name="aae273f" />
	<odin:gridDataCol name="aae013f" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
	<odin:gridColumn  header="系统跟踪流水号" dataIndex="aaz341f" width="100"  editor="text" edited="true"/>
	<odin:gridColumn  header="个人编号" dataIndex="aac001f" width="80"  editor="text" edited="true"/>
	<odin:gridColumn  header="转出地行政区划代码" dataIndex="aab301f" width="100" editor="text" edited="true"/>
	<odin:gridColumn  header="参保地行政区划代码" dataIndex="aab299f" width="100" editor="text" edited="true"/>
	<odin:gridColumn  header="参保地名称" dataIndex="aab300f" width="100" editor="text" edited="true"/>
	<odin:gridColumn  header="年份" dataIndex="aae001f" width="80"  editor="text" edited="true"/>
	<odin:gridColumn  header="缴费起始时间" dataIndex="aae041f" editor="text" edited="true" width="80"/>
	<odin:gridColumn  header="缴费终止时间" dataIndex="aae042f" editor="text" edited="true" width="80" />
	<odin:gridColumn  header="月数" dataIndex="aae202f" width="80" editor="text" edited="true" />
	<odin:gridColumn  header="月缴费基数" dataIndex="aae180f" editor="text" edited="true" width="100" />
	<odin:gridColumn  header="单位缴费比例" dataIndex="aaa042f" editor="text" edited="true" width="100" />
	<odin:gridColumn  header="单位缴费划入个人比例" dataIndex="aaa043f" editor="text" edited="true" width="100"/>
	<odin:gridColumn  header="个人缴费比例" dataIndex="aaa041f" editor="text" edited="true" width="100" />
	<odin:gridColumn  header="当年记账金额小计" dataIndex="aae381f" width="100" edited="true" editor="number"/>
	<odin:gridColumn  header="当年记账金额中的个人缴费部分" dataIndex="aae264f" editor="text" edited="true" width="100" />
	<odin:gridColumn  header="当年记账利息" dataIndex="aae269f" editor="text" edited="true" width="100" />
	<odin:gridColumn  header="当年记账利息中个人缴费部分" dataIndex="aae265f" width="100" edited="true" editor="number"/>
	<odin:gridColumn  header="至本年末账户累计储存额" dataIndex="aae382f" width="100" edited="true" editor="number"/>
	<odin:gridColumn  header="至本年末账户累计储存额中的个人缴费部分" dataIndex="aae273f" width="100" edited="true" editor="number"/>
	<odin:gridColumn  header="备注" dataIndex="aae013f" width="80" editor="text" edited="true" isLast="true"/>	
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
	</odin:gridJsonData>
</odin:editgrid>
<script>
Ext.onReady(function(){
	var oweData = window.dialogArguments;

//	document.all.aaz341.value=oweData.get("aaz341f");
	document.all.aab301.value=oweData.get("aab301f");
	document.all.aab299.value=oweData.get("aab299f");
	document.all.aae270.value=oweData.get("aae270f");
	document.all.aae405.value=oweData.get("aae405f");	
	odin.setSelectValue("aae140",oweData.get("aae140f"));
	odin.setSelectValue("aic113",oweData.get("aic113f"));
	odin.setSelectValue("aae173",oweData.get("aae173f"));
	odin.setSelectValue("aae473",oweData.get("aae473f"));
	odin.setSelectValue("aac028",oweData.get("aac028f"));
	odin.setSelectValue("aac004",oweData.get("aac004f"));
	document.all.aac001.value=oweData.get("aac001f");
	document.all.aac003.value=oweData.get("aac003f");
	document.all.aac006.value=oweData.get("aac006f");
	document.all.aac002.value=oweData.get("aac002f");
	document.all.aac010.value=oweData.get("aac010f");	
	document.all.aab004.value=oweData.get("aab004f");
	document.all.aac007.value=oweData.get("aac007f");
	document.all.aab305.value=oweData.get("aab305f");
	document.all.aac049.value=oweData.get("aac049f");
	document.all.aac032.value=oweData.get("aac032f");
	document.all.aae030.value=oweData.get("aae030f");
	document.all.aae031.value=oweData.get("aae031f");
	document.all.aae201.value=oweData.get("aae201f");
	document.all.aae035.value=oweData.get("aae035f");
	document.all.aae011.value=oweData.get("aae011f");
	document.all.aae036.value=oweData.get("aae036f");
	document.all.aic093.value=oweData.get("aic093f");
	document.all.aic089.value=oweData.get("aic089f");
	document.all.aic082.value=oweData.get("aic082f");
	document.all.aic083.value=oweData.get("aic083f");
	document.all.aic084.value=oweData.get("aic084f");
	document.all.aic102.value=oweData.get("aic102f");
	document.all.aad019.value=oweData.get("aad019f");
	document.all.aae013.value=oweData.get("aae013f");
	var AlertQueryLst=oweData.get("ic91");
	var gridItemStore=Ext.getCmp("list1").store;
	var itemData = new Array(AlertQueryLst.length);
	for(var i=0;i<AlertQueryLst.length;i++){
	itemData[i] = new Ext.data.Record({});
	itemData[i].data.isselect=true;
	itemData[i].data.aaz341f = AlertQueryLst[i].aaz341;
	itemData[i].data.aac001f = AlertQueryLst[i].aac001;
	itemData[i].data.aab301f = AlertQueryLst[i].aab301;
	itemData[i].data.aab299f = AlertQueryLst[i].aab299;
	itemData[i].data.aab300f = AlertQueryLst[i].aab300;
	itemData[i].data.aae001f = AlertQueryLst[i].aae001;
	itemData[i].data.aae041f = AlertQueryLst[i].aae041;
	itemData[i].data.aae042f = AlertQueryLst[i].aae042;
	itemData[i].data.aaa043f = AlertQueryLst[i].aaa043;
	itemData[i].data.aae202f = AlertQueryLst[i].aae202;
	itemData[i].data.aae180f = AlertQueryLst[i].aae180.toFixed(2);
	itemData[i].data.aaa042f = AlertQueryLst[i].aaa042.toFixed(4);
	itemData[i].data.aaa041f = AlertQueryLst[i].aaa041.toFixed(4);
	itemData[i].data.aae381f = AlertQueryLst[i].aae381.toFixed(2);
	itemData[i].data.aae264f = AlertQueryLst[i].aae264.toFixed(2);
	itemData[i].data.aae269f = AlertQueryLst[i].aae269.toFixed(2);
	itemData[i].data.aae265f = AlertQueryLst[i].aae265.toFixed(2);
	itemData[i].data.aae382f = AlertQueryLst[i].aae382.toFixed(2);
	itemData[i].data.aae273f = AlertQueryLst[i].aae273.toFixed(2);
	itemData[i].data.aae013f = AlertQueryLst[i].aae013;
	}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
	});
</script> 
</odin:base>
</body>
</html>
<tags:SysParam/>


