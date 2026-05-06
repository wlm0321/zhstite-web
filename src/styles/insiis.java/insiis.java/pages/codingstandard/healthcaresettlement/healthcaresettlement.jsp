<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保结算单</title>
<odin:head />
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src="healthcaresettlement.js"></script>

<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/common/feereleasecal/SaveVerifyAction.do?method=saveVerify">
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		    <tr>	 
	 	<odin:dateEdit property="ake010_1"  label="开始时间" onkeydown="doTab(this)" onblur="doTime(this)" required="true" size="21" />
	 	<odin:dateEdit property="ake010_2"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="21"/>
		<odin:textEdit property="aac001"  label="社保编码"  required="true" size="76" colspan="6" />
			</tr> 			    					   		
			 <td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>



<odin:grid autoFill="false" property="list" width="780" height="200" title="结算单基本信息" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="GAI001" />
  <odin:gridDataCol name="GAI002" />
  <odin:gridDataCol name="GAI003" />
  <odin:gridDataCol name="GAI004" />
  <odin:gridDataCol name="GAI005" />
  <odin:gridDataCol name="GAI006" />
  <odin:gridDataCol name="GAI007" />
  <odin:gridDataCol name="GAI008" />
  <odin:gridDataCol name="GAI009" />
  <odin:gridDataCol name="GAI010" />
  <odin:gridDataCol name="GAI011" />  
  <odin:gridDataCol name="GAI012" /> 
   <odin:gridDataCol name="GAI013" /> 
  <odin:gridDataCol name="GAI014" />
   <odin:gridDataCol name="GAI015" />  
  <odin:gridDataCol name="GAI016" /> 
   <odin:gridDataCol name="GAI017" /> 
  <odin:gridDataCol name="GAI018" /> 
  <odin:gridDataCol name="GAI019" /> 
  <odin:gridDataCol name="GAI020" /> 
  <odin:gridDataCol name="GAI021"  isLast="true"/> 
</odin:gridJsonDataModel>

<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="清单流水号" dataIndex="GAI001" hidden="true"  width="100"/>
  <odin:gridColumn  header="定点医疗机构名称" dataIndex="GAI002" hidden="true"  width="100"/>
  <odin:gridColumn  header="定点医疗机构代码" dataIndex="GAI003"  hidden="true" codeType="aae016" editor="select"  width="60"/>
  <odin:gridColumn  header="医保结算等级" dataIndex="GAI004"  hidden="true"  width="100"/>
  <odin:gridColumn  header="医保编号" dataIndex="GAI005" hidden="true" width="100"/>
  <odin:gridColumn  header="病案号" dataIndex="GAI006"  hidden="true" width="100"/>
  <odin:gridColumn  header="申报时间" dataIndex="GAI007"  hidden="true"  width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="GAI008"   width="120"/>
  <odin:gridColumn  header="性别" dataIndex="GAI009"   width="100"/>
  <odin:gridColumn  header="出生日期" dataIndex="GAI010"  editor="date"   width="100"/>
  <odin:gridColumn  header="年龄" dataIndex="GAI011"  hidden="true" width="100"/>
  <odin:gridColumn  header="国籍" dataIndex="GAI012"  hidden="true" width="100"/>
    <odin:gridColumn  header="（年龄不足1周岁）年龄天数" dataIndex="GAI013"  hidden="true" width="100"/>
  <odin:gridColumn  header="民族" dataIndex="GAI014"  hidden="true" width="100"/>
    <odin:gridColumn  header="患者证件类别" dataIndex="GAI015"   width="100"/>
  <odin:gridColumn  header="患者证件号码" dataIndex="GAI016"  width="100"/>
    <odin:gridColumn  header="职业" dataIndex="GAI017"  hidden="true" width="100"/>
      <odin:gridColumn  header="现住址" dataIndex="GAI018"    width="100"/>
  <odin:gridColumn  header="工作单位名称" dataIndex="GAI019"  hidden="true"   width="100" /> 
  <odin:gridColumn  header="工作单位地址" dataIndex="GAI020" hidden="true" width="100" /> 
  <odin:gridColumn  header="单位电话" dataIndex="GAI021" hidden="true" width="100" isLast="true"/> 
</odin:gridColumnModel>
<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
	</odin:grid>
	</odin:form>  
</odin:base>
</body>
</html>


