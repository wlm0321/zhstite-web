<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>符合退休条件的人员查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Retirement.js"></script>

 <odin:form action="/com/insigma/siis/local/module/medicalmgmt/outpacientverify/SaveAction.do?method=save" method="post">
<odin:gridSelectColJs name="aac004" codeType="aac004" />
<odin:gridSelectColJs name="aac008" codeType="aac008" />
<odin:gridWithPagingTool property="gridKc24" autoFill="false" title="符合退休条件人员信息" pageSize="10" 
      url="/common/pageQueryAction.do?method=query" width="785" height="250" isFirstLoadData="true"   rowDbClick="dorowClick"  >
<odin:gridJsonDataModel id="aaz216" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz216"/>
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aac004"/>
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac006" />
  <odin:gridDataCol name="aac008"/>
  <odin:gridDataCol name="aae013" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
  <odin:gridColumn  hidden="true" header="人员ID"  dataIndex="aac001" />
  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
  <odin:gridColumn  header=" 性别 "  dataIndex="aac004" width="50" codeType="aac004" editor="select"/>
  <odin:gridColumn  header=" 身份证 "  dataIndex="aae135" width="130"/>
  <odin:gridColumn  header="出生日期"  dataIndex="aac006" width="80"/>
  <odin:gridColumn  header="参保状态"  dataIndex="aac008" width="80" codeType="aac008" editor="select"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]
			    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

</odin:form>
<script>
	Ext.onReady(function(){		
		 query();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />

