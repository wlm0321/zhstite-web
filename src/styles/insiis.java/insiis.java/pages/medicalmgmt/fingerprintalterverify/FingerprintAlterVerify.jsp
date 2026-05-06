<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>指纹更改审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/fingerprintalterverify/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="queryFingerVerifyStub.js"></script>
<script type="text/javascript" src="FingerprintAlterVerify.js"></script>
	
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="审核通过" handler="save"/>
	<odin:buttonForToolBar isLast="true"  text="审核不通过" handler="update"/>
</odin:toolBar>
<table width="98%" >

<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <tags:BasicPeopleInfoSimple />
			     <odin:textEdit property="aac003" label="姓名" readonly="true" size="20"></odin:textEdit>
			     <odin:textEdit property="aae135" label="身份证号码" readonly="true" size="22"></odin:textEdit>
			   </tr>
			   <tr>
			     <odin:textIconEdit property="akb020" label="就诊医院" readonly="true" iconClick="openHospitalInfoCommonQuery"  width="145" />
			     <odin:textEdit property="akc190" label="住院号" size="20"/>
			     <odin:hidden property="aaz107"/>
			     <odin:hidden property="biaoji"/>
			     <td></td>
			     <td align="left" colspan="1"><odin:button text="查询" handler ="query" /></td>
			   </tr>		   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

<odin:gridSelectColJs name="eke075" codeType="EKE066"/>
<odin:gridSelectColJs name="eke066" codeType="EKE066"/>
<odin:gridSelectColJs name="ekz023" codeType="EKZ023"/>
<odin:editgrid property="grid1" autoFill="false" title="指纹更改申请信息" width="768" height="300">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="eke075" />
		  <odin:gridDataCol name="eke066" />
		  <odin:gridDataCol name="ekz023" />  
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />
		  <odin:gridDataCol name="aae044"/>
		  <odin:gridDataCol name="akc190" />
		  <odin:gridDataCol name="ekz024" />
		  <odin:gridDataCol name="ake023" />
		  <odin:gridDataCol name="ekc005" />
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae031" />
		  <odin:gridDataCol name="ekc006" />
		  <odin:gridDataCol name="ekc007" />
		  <odin:gridDataCol name="aaz217" />
		  <odin:gridDataCol name="ekc008" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		  <odin:gridColumn header="选择" width="50" dataIndex="check" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="原比对结果" codeType="EKE066" editor="select" edited="false" dataIndex="eke075" width="80"/>
		  <odin:gridColumn  header="现比对结果" codeType="EKE066" editor="select" edited="false" dataIndex="eke066" width="80"/>
		  <odin:gridColumn  header="更改原因" codeType="EKZ023" editor="select" edited="false" dataIndex="ekz023" width="80" />
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="60"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
		  <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="60"/>
		  <odin:gridColumn  header="住院号" dataIndex="akc190" width="60"/>
		  <odin:gridColumn  header="病案号" dataIndex="ekz024" width="60"/>
		  <odin:gridColumn  header="入院科室"  dataIndex="ake023" width="60"/>
		  <odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="60"/>
		  <odin:gridColumn  header="入院时间"  dataIndex="aae030" width="60"/>
		  <odin:gridColumn  header="出院时间"  dataIndex="aae031" width="60"/>
		  <odin:gridColumn  header="指纹编码"  dataIndex="ekc006" width="60"/>
		  <odin:gridColumn  header="指纹特征码1"  dataIndex="ekc007" width="100"/>
		  <odin:gridColumn hidden="true" header="人员就诊ID"  dataIndex="aaz217" width="100"/>
		  <odin:gridColumn  header="指纹特征码2"  dataIndex="ekc008" width="100" isLast="true"/>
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

