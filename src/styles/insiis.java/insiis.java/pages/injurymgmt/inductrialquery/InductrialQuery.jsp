<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤保险待遇统计查询</title>
<odin:head/>
<script type="text/javascript" src="InductrialQuery.js"></script>
<script type="text/javascript" src="takeac01Stub.js"></script>
<script type="text/javascript" src="selectqueryStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:tabCont itemIndex="tab1" className="tab1">
<div id="one">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="查询" handler="query" isLast="true"/>
</odin:toolBar>
<tags:CivilInfo  onPersonSelected="queryaac001" onPersonCleared=""/>
<odin:groupBox title="单位信息">
				<table width="100%" border="0" cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="554" selectFailure="orgSearch" />
					</tr>
			    </table>		       
		    </odin:groupBox>
<odin:groupBox title="查询条件">

<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:hidden property="eae031"/>
		<odin:select property="aab301" label="行政区" filter=" aaa102 in('330402','330403','330411') "  codeType="AAB301"></odin:select>
		<odin:textEdit property="aae135" label="身份证或个人社保号"  />
		<odin:textEdit property="aac003" label="姓名" />
	</tr>
	<tr>
		<tags:SysParam/>
		<odin:dateEdit property="aae002" label="年月" required="true"   format="Ym"/>
		<odin:textEdit property="scbz" label="一次性伤残补助" />
		<odin:textEdit property="elc007" label="医疗费用" />
	</tr>
	<tr>
		<odin:textEdit property="ylbz" label="一次性医疗补助"  />
		<odin:textEdit property="gwbz" label="一次性工亡补助" />
		<odin:textEdit property="zsf" label="丧葬费"/>
	</tr>
	<tr>
		<odin:textEdit property="jdf" label="鉴定费"  />
		<odin:select property="elc054" label="是否第三方补差" codeType="ELC054" editor="false" ></odin:select>
		
	</tr>
</table>	
</odin:groupBox>

<odin:hidden property="filter" value=""/>
<odin:hidden property="filter_1" value=""/>
<odin:hidden property="aac001" />

<odin:gridSelectColJs name="elc054_1" codeType="ELC054" ></odin:gridSelectColJs>

<odin:gridWithPagingTool property="grid" topToolBar="myToolBar"  width="786" height="300" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac003_1"/>
	  <odin:gridDataCol name="aae135_1"/>
	  <odin:gridDataCol name="aab001"/>
	  <odin:gridDataCol name="aab004"/>
	  <odin:gridDataCol name="alc020_1"/>
	  <odin:gridDataCol name="scbz"/>
	  <odin:gridDataCol name="elc007_1"/>
	  <odin:gridDataCol name="ylbz"/>
	  <odin:gridDataCol name="gwbz"/>
	  <odin:gridDataCol name="zsf"/> 
	  <odin:gridDataCol name="jdf"/>
	  <odin:gridDataCol name="elc019_1"/>
	  <odin:gridDataCol name="elc054_1" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="姓名" width="80"  edited="false" dataIndex="aac003_1" />
  	  <odin:gridColumn  header="身份证" width="80"  edited="false" dataIndex="aae135_1" />
  	  <odin:gridColumn  header="单位编码" width="50" edited="false" dataIndex="aab001" />
  	  <odin:gridColumn  header="单位名称" width="50" edited="false" dataIndex="aab004" />
  	  <odin:gridColumn  header="工伤时间" width="50" edited="false" dataIndex="alc020_1" />
  	  <odin:gridColumn  header="一次性伤残补助" width="60" edited="false" dataIndex="scbz" />
  	  <odin:gridColumn  header="医疗费用" width="60" edited="false" dataIndex="elc007_1" />
  	  <odin:gridColumn  header="一次性医疗补助"  width="70" edited="false"  dataIndex="ylbz" />
	  <odin:gridColumn  header="一次性工亡补助"  width="50"  dataIndex="gwbz" edited="false"  />
	  <odin:gridColumn  header="葬丧费"   width="60"  dataIndex="zsf" edited="false" />
	  <odin:gridColumn  header="鉴定费"  width="60"  dataIndex="jdf"  edited="false"/>
	  <odin:gridColumn  header="伙食费"   width="70" dataIndex="elc019_1" edited="false" />
	  <odin:gridColumn  header="是否第三方补差"   width="70" dataIndex="elc054_1"  editor="select" codeType="ELC054" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>	
</odin:gridWithPagingTool>


</div>
</odin:tabCont >





</odin:base>
</body>
<script>
	Ext.onReady(function(){
	 	var date=SysParam.pyym;
	 	document.all.aae002.value = date;
	});
</script>
</html>


