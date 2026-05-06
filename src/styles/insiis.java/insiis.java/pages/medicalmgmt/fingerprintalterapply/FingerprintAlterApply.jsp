<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>指纹比对结果更改</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/fingerprintalterapply/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="queryFingerprintAlterStub.js"></script>
<script type="text/javascript" src="FingerprintAlterApply.js"></script>

<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:fill/>
	<odin:buttonForToolBar isLast="true"  text="比对成功(<U>S</U>)" handler="save"/>
</odin:toolBar>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table width="98%">

<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <tags:BasicPeopleInfoSimple />
			     <odin:textEdit property="aac003" label="姓名" ></odin:textEdit>
			     <odin:textEdit property="aae135" label="身份证号码" ></odin:textEdit>
			   </tr>
			   <tr>
			     <odin:select property="akb020" codeType="AKB020" label="就诊医院" />
			     <odin:textEdit property="akc190" label="住院号" />
			     <odin:select property="eke066" codeType="EKE066" label="比对结果" />
			   </tr>
			   	<tr>  
			   		<odin:select property="yszw" label="原始指纹码" data="['1','存在'],['2','不存在']" /> 
                    <odin:select property="ybbj" label="医保标记" data="['1','城保'],['2','农保']" /> 
			     	 <td></td>
                     <td width="30" ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
               </tr>			   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

<odin:gridSelectColJs name="eke066_str" codeType="EKE066"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke066" codeType="EKE066"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz107" codeType="AAZ107"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ekz023" codeType="EKZ023"></odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false" title="指纹比对信息" width="768" height="300">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />  
		  <odin:gridDataCol name="aaz107"/>
		  <odin:gridDataCol name="akc190" />
		  <odin:gridDataCol name="ekz024" />
		  <odin:gridDataCol name="ake023" />
		  <odin:gridDataCol name="ekc004" />
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="ekc006" /> 
		  <odin:gridDataCol name="eke066" />
		  <odin:gridDataCol name="eke066_str" />
		  <odin:gridDataCol name="aaz217" />
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="ekz023" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		  <odin:gridColumn  dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="60"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
		  <odin:gridColumn  header="就诊医院" edited="false" editor="select" dataIndex="aaz107" codeType="AAZ107" width="100"/>
		  <odin:gridColumn  header="住院号" dataIndex="akc190" width="60"/>
		  <odin:gridColumn  header="病案号" dataIndex="ekz024" width="60"/>
		  <odin:gridColumn  header="入院科室"  dataIndex="ake023" width="60"/>
		  <odin:gridColumn  header="诊断疾病" dataIndex="ekc004" width="60"/>
		  <odin:gridColumn  header="入院时间"  dataIndex="aae030" width="60"/>
		  <odin:gridColumn  header="指纹编码"  dataIndex="ekc006" width="60"/>
		  <odin:gridEditColumn header="比对结果" edited="true" editor="select" dataIndex="eke066" codeType="EKE066" width="80"/>
		  <odin:gridEditColumn hidden="true" header="修改前比对结果"  editor="select" dataIndex="eke066_str" codeType="EKE066" width="80"/>
		  <odin:gridColumn  hidden="true" header="人员医疗就诊ID" dataIndex="aaz217"/>
		  <odin:gridColumn  hidden="true" header="人员ID" dataIndex="aac001"/>
		  <odin:gridEditColumn header="更改原因" editor="select" dataIndex="ekz023" codeType="EKZ023" width="80" isLast="true"/>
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

