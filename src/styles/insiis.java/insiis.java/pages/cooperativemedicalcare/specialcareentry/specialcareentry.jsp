<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>优抚人员录入</title>
<odin:head/>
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
<script type="text/javascript" src="specialcareentry.js"></script>
<script type="text/javascript" src="checkInsureInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/specialcareentry/SaveAction.do?method=save" method="post">
<table width="100%">
       <odin:hidden property="aae030"/> 
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td>
				       <odin:panel title="盘片格式和代码查询" property="panel0" contentEl="div0" collapsible="true" collapsed="false" frame="true" />
				     </td>
				   </tr>
				   <tr>
				     <td><label id="fileTitle" style="font-size:12px;color:black;"><b>文件路径:</b></label><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>
<div id="div0">
	<label id="ppgs1" style="font-size:12px;color:blue;"><b>盘片格式:</b><br></label>
	<label id="ppgs11" style="font-size:12px;color:blue;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<序号> <所属区> <镇街道> <村社区> <姓名> <性别> <身份证> <家庭地址> <属别> <属于时期> <残疾等级> <残疾类别> <户口类别> <10%的门诊费（元/年）> <优抚补助比例> <开始时间> <结束时间> <备注><br><br></label>
	<label id="ppgs2" style="font-size:12px;color:blue;"><b>优抚补助比例格式:</b><br></label>
	<label id="ppgs21" style="font-size:12px;color:blue;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;以两位小数格式导入,例如:</label>
	<label id="ppgs22" style="font-size:12px;color:red;">&nbsp;&nbsp;0.58<br></label>
</div>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac139" codeType="EAC139" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac140" codeType="EAC140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac141" codeType="EAC141" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac142" codeType="EAC142" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac143" codeType="EAC143" ></odin:gridSelectColJs>
<odin:editgrid property="acn5" topBarId="myToolBar1"  title="导入人员列表" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aab301"/>
  <odin:gridDataCol name="eab009"/>
  <odin:gridDataCol name="eab030"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aac004"/>
  <odin:gridDataCol name="aae135"/>  
  <odin:gridDataCol name="aae006"/>
  <odin:gridDataCol name="eac139"/>
  <odin:gridDataCol name="eac140"/>
  <odin:gridDataCol name="eac141"/>
  <odin:gridDataCol name="eac142"/>
  <odin:gridDataCol name="eac143"/>
  <odin:gridDataCol name="eac144"/>
  <odin:gridDataCol name="eac146"/>
  <odin:gridDataCol name="aae013"/>
  <odin:gridDataCol name="aae140"/> 
  <odin:gridDataCol name="eae020"/>
  <odin:gridDataCol name="aae030"/> 
  <odin:gridDataCol name="aae031"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="acn5"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="45"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="单位编码" dataIndex="aaz001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="所属区"  dataIndex="aab301" width="60" editor="select" codeType="AAB301" edited="false"/>
  <odin:gridColumn  header="镇街道"  dataIndex="eab009" width="60" editor="select" codeType="EAB009" edited="false"/>
  <odin:gridColumn  header="村社区"  dataIndex="eab030" width="60" edited="false"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
  <odin:gridColumn  header="性别"  dataIndex="aac004" width="60" edited="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="135" edited="false" />
  <odin:gridColumn  header="家庭地址"  dataIndex="aae006" width="100" edited="false"/>
  <odin:gridColumn  header="属别"  dataIndex="eac139" width="60" editor="select" codeType="EAC139" edited="false"/>
  <odin:gridColumn  header="属于时期"  dataIndex="eac140" width="80" editor="select" codeType="EAC140" edited="false"/>
  <odin:gridColumn  header="残疾等级"  dataIndex="eac141" width="80" editor="select" codeType="EAC141" edited="false"/>
  <odin:gridColumn  header="残疾类别"  dataIndex="eac142" width="80" editor="select" codeType="EAC142" edited="false"/>
  <odin:gridColumn  header="户口类别"  dataIndex="eac143" width="80" editor="select" codeType="EAC143" edited="false"/>
  <odin:gridColumn  header="10%的门诊费（元/年）"  dataIndex="eac144" width="80" edited="false"/>
  <odin:gridColumn  header="优抚补助比例"  dataIndex="eac146" width="80" edited="false"/>
  <odin:gridColumn  header="备注"  dataIndex="aae013" width="100" edited="false"/>
  <odin:gridColumn  header="大险种" dataIndex="aae140" width="50" editor="select" codeType="AAE140" edited="false" hidden="true"/> 
  <odin:gridColumn  header="小险种" dataIndex="eae020" width="50" editor="select" codeType="EAE020" edited="false" hidden="true"/> 
  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="75" edited="false" hidden="false"/>
  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="75" edited="false" hidden="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="500" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>
<odin:hidden property="assistanceflag" value="0"/>
</odin:form>
<script>
	Ext.onReady(function(){
		var data=SysParam.opym;
		document.all.aae030.value=data;
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

