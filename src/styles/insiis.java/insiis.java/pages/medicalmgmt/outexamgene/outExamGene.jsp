<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>异地体检费数据生成</title>
<odin:head/>
</head>
<tags:SysParam/>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="outExamGene.js"></script>
<br>
<br>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>C</U>)" handler="save"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/outexamgene/SaveAction.do?method=save">
<table width="98%" >
<tr>
 <td>
  <odin:groupBox title="查询信息">
   <table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   	   <odin:tabLayOut/>
	        <tr>
		     <odin:textEdit property="eke054" label="年度" required="true" size ="17"/>
		     <tags:BasicPeopleInfoSimple inputWidth="140"/>
 			 <td align="left" colspan="1"><td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
   			</tr>
 		   	<odin:hidden property="aac003"/>
   			<odin:hidden property="aae135"/>
   </table>
  </odin:groupBox>
 </td>
</tr>
</table>
<odin:hidden property="grid1Data"/>
<odin:gridSelectColJs name="aab301" codeType="aab301"/>
<odin:gridSelectColJs name="eab009" codeType="eab009"/>
<odin:gridSelectColJs name="aae140" codeType="aae140"/>
<odin:gridSelectColJs name="aae050" codeType="aae050"/>
<odin:gridSelectColJs name="aae053" codeType="aae053"/>
<odin:gridSelectColJs name="aae054" codeType="aae054"/>
<odin:gridSelectColJs name="aae055" codeType="aae055"/>
<odin:gridWithPagingTool property="grid1" autoFill="false" title="体检费信息" url="/common/pageQueryAction.do?method=query" width="778" height="400" pageSize="500">
<odin:gridJsonDataModel>
   <odin:gridDataCol name="check"/>
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aae001"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac003"/>
   <odin:gridDataCol name="aae135"/>
   <odin:gridDataCol name="aab301"/>
   <odin:gridDataCol name="eab009"/>
   <odin:gridDataCol name="aae140"/>
   <odin:gridDataCol name="aae050"/>
   <odin:gridDataCol name="aae053"/>
   <odin:gridDataCol name="aae054"/>
   <odin:gridDataCol name="aae055"/>
   <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true" />
  <odin:gridColumn  header="人员ID" dataIndex="aac001" hidden="true" />
  <odin:gridColumn  header="体检年度" dataIndex="aae001" hidden="true" />
  <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" editor="text" width="80" />
  <odin:gridColumn  header="姓名" dataIndex="aac003" edited="false" editor="text" width="60" />
  <odin:gridColumn  header="身份证号" dataIndex="aae135" edited="false" editor="text" width="140" />
  <odin:gridColumn  header="户籍所属区县" dataIndex="aab301" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="户籍所属镇街道" dataIndex="eab009" editor="select" edited="false" width="100" />
  <odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="年龄段" dataIndex="aae050" editor="select" edited="false" width="120" />
  <odin:gridColumn  header="是否事业中人" dataIndex="aae053" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="是否事业老人" dataIndex="aae054" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="是否省属单位" dataIndex="aae055" editor="select" edited="false" width="80" />
  <odin:gridColumn  header="备注" dataIndex="aae013" editor="text" edited="false" width="100" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
    	data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:form>
</odin:base>
</body>
<script>
	Ext.onReady(function(){
	   	var date=SysParam.sysdate;
	    var ym=date.format('Ym');
	    var sql=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
        var params = {};
        params.querySQL = sql;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;  
        document.all.eke054.value =data[0].aae001;
	});
</script>
</html>

