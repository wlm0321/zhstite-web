<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>   
			 <odin:textIconEdit property="eac012" label="医疗机构" required="true" size="15"/>			 
			 <odin:select property="AKA130" label="医疗类型" disabled="true" data="" size="15" required="true"/>
			 <odin:textEdit property="ac012" label="医疗年度" required="true" size="15"/>			 
			<td align="left"><odin:button text="查询" handler ="doSave" /></td>
		   </tr>      				 
		</table>
	</odin:groupBox>  
</td>
</tr>
</table>

		<odin:editgrid property="gri6d8" autoFill="false" width="750" height="200" title="结算信息">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="EKB030" />
		  <odin:gridDataCol name="EKB024" />
		  <odin:gridDataCol name="AKB021" />
		  <odin:gridDataCol name="EKC053" />
		  <odin:gridDataCol name="EKC109" />
		  <odin:gridDataCol name="EKC055" />
		  <odin:gridDataCol name="EKC058" type="float"/>
		  <odin:gridDataCol name="AKB060" type="float"/>
		  <odin:gridDataCol name="AKB061" type="float"/>
		  <odin:gridDataCol name="AKB062" type="float"/>
		  <odin:gridDataCol name="AKB094" type="float"/>
		  <odin:gridDataCol name="TCRS" type="float"/>
		  <odin:gridDataCol name="AKB064" type="float"/>
		  <odin:gridDataCol name="AKB074" type="float"/>
		  <odin:gridDataCol name="AKA162" type="float"/>
		  <odin:gridDataCol name="EKB005" type="float"/>
		  <odin:gridDataCol name="EKB004" type="float"/>
		  <odin:gridDataCol name="EKB025" type="float"/>
		  <odin:gridDataCol name="EKB035" type="float"/>
		  <odin:gridDataCol name="EKB009" isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="医疗机构编号" dataIndex="EKB030" width="100"/>
		  <odin:gridColumn  header="机构名称" dataIndex="EKB024" width="80"/>
		  <odin:gridColumn  header="结算开始时间" dataIndex="AKB021" width="100"/>
		  <odin:gridColumn  header="结算结束时间" dataIndex="EKC053" width="100"/>
		  <odin:gridColumn  header="常规人次" dataIndex="EKC109" width="80"/>
		  <odin:gridColumn  header="非常规人次" dataIndex="EKC055" width="100"/>
		  <odin:gridColumn  header="常规统筹费用" dataIndex="EKC058" width="100"/>
		  <odin:gridColumn  header="常规定额费用" dataIndex="AKB060" width="100"/>
		  <odin:gridColumn  header="常规暂留费用" dataIndex="AKB061" width="100"/>
		  <odin:gridColumn  header="非常规统筹费用" dataIndex="AKB062" width="100"/>
		  <odin:gridColumn  header="非常规病人已结定额费用" dataIndex="AKB094" width="150"/>
		  <odin:gridColumn  header="常规节超费用" dataIndex="TCRS" width="100"/>
		  <odin:gridColumn  header="非常规剩余费用" dataIndex="AKB064" width="100"/>
		  <odin:gridColumn  header="非常规专家扣款费用" dataIndex="AKB074" width="120"/>
		  <odin:gridColumn  header="已付非常规费用" dataIndex="AKA162" width="100"/> 
		  <odin:gridColumn  header="非常规应付总额" dataIndex="EKB005" width="100"/>
		  <odin:gridColumn  header="应付总额" dataIndex="EKB004" width="80"/>
		  <odin:gridColumn  header="年度考核扣款" dataIndex="EKB025"  width="100"/>
		  <odin:gridColumn  header="实付总额" dataIndex="EKB035"  width="80" />
		  <odin:gridEditColumn  header="审核状态" dataIndex="EKB009" width="80" selectData="['1', '通过'],['2', '未通过']" editor="select" isLast="true"/>
		</odin:gridColumnModel>
		<odin:griddata>
		        ['1','','','','',,,,,,,,]
		</odin:griddata>		
		</odin:editgrid>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"><odin:button text="操作日志" handler ="doSave"/></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="打印" handler ="doSave" /></td>
    <td width="40"><odin:button text="结算" handler ="doSave" /></td>
    <td width="40"><odin:button text="关闭" handler ="doSave" /></td>
   </tr>
</table>  

</odin:base>
</body>
</html>

