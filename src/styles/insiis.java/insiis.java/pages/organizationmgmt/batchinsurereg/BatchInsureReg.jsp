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
<script type="text/javascript" src="BatchInsureReg.js"></script>
<script type="text/javascript" src="getEa01InfoStub.js"></script>
<script type="text/javascript" src="getOrgInfoFormTaxInterfaceStub.js"></script>
<script type="text/javascript" src="checkBatchInsureRegStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
</head>
<body>
<tags:ShortcutKey/>
<tags:BasicExcelReadAndExp/>
<table>
	<tr>
		<td height="26">&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"  iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/batchinsurereg/SaveAction.do?method=save" method="post">
<odin:groupBox title="单位信息">
<table>
    <odin:tabLayOut />
	<tr>
		<odin:select property="aab020" label="经济类型" maxlength="3"  codeType="AAB020"  onchange="changeAab020"/>
		<odin:select property="aab019" label="单位类型" maxlength="3"  filter="aaa102='10' or aaa102='60'" codeType="AAB019" onchange="getAae140" />
		<odin:select property="aab454" label="征收标记" maxlength="3"  codeType="AAB454" value="3"/>
	</tr>
</table>
</odin:groupBox>
<odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="aab033"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab453" codeType="aab453"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab020" codeType="AAB020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab022" codeType="AAB022"></odin:gridSelectColJs>
<odin:editgrid property="ab02" title="险种信息" width="782" height="220"  autoFill="false" beforeedit="filterAaz289">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="aae140" />
		<odin:gridDataCol name="aab033" />
		<odin:gridDataCol name="aaz289" />
		<odin:gridDataCol name="aab453" />
		<odin:gridDataCol name="eab023" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn header="selectall" gridName="ab02" width="50"
			dataIndex="check" editor="checkbox" edited="true" />
		<odin:gridColumn id="yes" header="险种类型" width="100"
			dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
		<odin:gridColumn header="征收方式" width="160" dataIndex="aab033"
			codeType="AAB033" editor="select" />
		<odin:gridColumn header="征收费率" width="250" dataIndex="aaz289"
			editorId="aaz289_filter" codeType="AAZ289" editor="select" />
		<odin:gridColumn header="缴费周期" width="100" dataIndex="aab453"
			codeType="AAB453" editor="select" />
	    <odin:gridColumn header="核定人数" width="80" dataIndex="eab023"
		    editor="text" edited="true" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>
</odin:editgrid>
<odin:groupBox title="单位基本信息盘片导入">
	<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
	   </tr>			    		   
	</table>
</odin:groupBox>	
<odin:toolBar property="myToolBar">	
  <odin:fill></odin:fill>  
  <odin:buttonForToolBar text="过滤已选中信息" handler="filterCheckedInGrid" split="true"></odin:buttonForToolBar> 
  <odin:separator />
  <odin:buttonForToolBar text="过滤未选中信息" handler="filterNotCheckedInGrid" split="true"></odin:buttonForToolBar> 
  <odin:separator />
  <odin:buttonForToolBar text="取消单位过滤" handler="cancelfilterInGrid" split="true"></odin:buttonForToolBar>  
  <odin:separator />
  <odin:buttonForToolBar text="导出盘片" handler="expDb01" split="true" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	
<odin:editgrid property="db01" title="地税接口单位基本信息" topBarId="myToolBar" width="782" height="250"  autoFill="false">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="eab001" />
		<odin:gridDataCol name="aab030" />
		<odin:gridDataCol name="aae044" />
		<odin:gridDataCol name="aae006" />
		<odin:gridDataCol name="aae053" />
		<odin:gridDataCol name="aae045" />
		<odin:gridDataCol name="aae046" />
		<odin:gridDataCol name="aae005_faren" />
		<odin:gridDataCol name="aab020" />
		<odin:gridDataCol name="aab022" />
		<odin:gridDataCol name="aae008" />
		<odin:gridDataCol name="aae010" />
		<odin:gridDataCol name="aae010" />
		<odin:gridDataCol name="aae004_jiaofei" />
		<odin:gridDataCol name="aae005_jiaofei" />
		<odin:gridDataCol name="eab009"/>	
		<odin:gridDataCol name="aae007"/>
		<odin:gridDataCol name="error" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn header="selectall" gridName="db01" width="50" dataIndex="check" editor="checkbox" edited="true" />
		<odin:gridColumn header="单位编码" width="80" dataIndex="eab001"  />
		<odin:gridColumn header="税号" width="120" dataIndex="aab030"  />
		<odin:gridColumn id="yes" header="企业名称" width="100" dataIndex="aae044" />
		<odin:gridColumn header="企业地址" width="160" dataIndex="aae006"  />
		<odin:gridColumn header="组织机构代码" width="90" dataIndex="aae053" />
		<odin:gridColumn header="法人姓名" width="100" dataIndex="aae045" />
		<odin:gridColumn header="法人身份证号" width="100" dataIndex="aae046" />
		<odin:gridColumn header="法人联系电话" width="100" dataIndex="aae005_faren" />
		<odin:gridColumn header="经济性质" width="100" dataIndex="aab020" codeType="AAB020" editor="select"/>
		<odin:gridColumn header="所属行业" width="100" dataIndex="aab022" codeType="AAB022" editor="select"/>
		<odin:gridColumn header="开户银行" width="100" dataIndex="aae008" />
		<odin:gridColumn header="银行帐号" width="100" dataIndex="aae010" />
		<odin:gridColumn header="缴费专管员姓名" width="100" dataIndex="aae004_jiaofei" />
		<odin:gridColumn header="缴费专管员联系电话" width="100" dataIndex="aae005_jiaofei" />
		<odin:gridColumn header="所属街道" width="100" dataIndex="eab009" codeType="EAB009" editor="select"/>	
		<odin:gridColumn header="邮编" width="100" dataIndex="aae007"/>
		<odin:gridColumn header="错误信息" width="250" dataIndex="error" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>
</odin:editgrid>
</odin:form>
</body>
</html>

