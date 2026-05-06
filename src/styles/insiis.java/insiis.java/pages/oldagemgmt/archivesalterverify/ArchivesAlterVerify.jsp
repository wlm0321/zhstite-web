<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休档案变更审核</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');
			  }
			   function doquery()
			  {
			      alert('查询单击事件触发！');
			  }
</script>

<table width="98%" align="center">
<tr>
	<td>
		<odin:groupBox title="查询">
			<table border="0" id="myform" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <!--
			     <odin:select property="bgywlx" editor="true"  data="['0', '退休档案变更'],['1', '供养档案变更'],['2', '工伤档案变更'],['3', '工伤等级变更']" value="退休档案变更" label="业务类型" required="true"></odin:select>
			     -->   
			     <odin:textEdit property="psname" label="姓名" size="10" />   
				 <odin:textEdit property="iscode" label="身份证" size="15" />
			     <odin:select property="sex" editor="true" data="['1', '男'],['2', '女']" label="性别" size="5" required="false" ></odin:select>
				 <odin:textEdit property="aac001" label="社保编号" size="15" />
    			 <td width="60" align="center"><odin:button text="&nbsp查询&nbsp" handler ="doquery" /></td>
			   </tr>
			</table>
		</odin:groupBox>
	</td>
 <table align="center"><tr><td valign="top"><div id="div_grid"></div></td></tr>
 <tr><td valign="top"><div id="div_grid2"></div></td></tr>
 </table>
	<odin:gridWithCheckBox property="grid1" applyTo="div_grid" title="变更人员" width="750" height="160" >
	<odin:gridDataModel>
	  <odin:gridDataCol name="prseno" />
	  <odin:gridDataCol name="psname" />
	  <odin:gridDataCol name="iscode" />
	  <odin:gridDataCol name="sex" />
	  <odin:gridDataCol name="aac001" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
	  <odin:gridSmColumn />
	  <odin:gridColumn id="yes" header="序号" width="20" dataIndex="prseno" />
	  <odin:gridColumn  header="姓名" dataIndex="psname" />
	  <odin:gridColumn  header="身份证" width="100" dataIndex="iscode" />
	  <odin:gridColumn  header="性别" dataIndex="sex" />
	  <odin:gridColumn  header="社保编号" dataIndex="aac001" isLast="true"/>
	</odin:gridColumnModel>
	<odin:griddata>
	        ['1','张平','330121198101011012','1','111'],
	        ['2','王明','330121198701011212','1','123']
	</odin:griddata>		
	</odin:gridWithCheckBox>


	<odin:grid property="grid2" applyTo="div_grid2" title="变更人员的详细信息" width="750" height="260">
	<odin:gridDataModel>
	  <odin:gridDataCol name="id" />
	  <odin:gridDataCol name="table" />
	  <odin:gridDataCol name="col" />   
	  <odin:gridDataCol name="zs" />
	  <odin:gridDataCol name="old" />
	  <odin:gridDataCol name="new" isLast="String"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  <odin:gridColumn  id="yes" header="变更单号" width="20" dataIndex="id" />
	  <odin:gridColumn  header="表名" width="20" dataIndex="table" />
	  <odin:gridColumn  header="字段名" width="20" dataIndex="col" />
	  <odin:gridColumn  header="注释"  dataIndex="zs" />
	  <odin:gridColumn  header="变更前的值" dataIndex="old" />
	  <odin:gridColumn  header="变更后的值" dataIndex="new" isLast="true"/>
	</odin:gridColumnModel>
	<odin:griddata>
	        ['10001','AC01','PSNAME','姓名','王平','王平平'],
	        ['10002','AC01','ISCode','身份证','330123197003031012','330123197003031011'],
	        ['10003','AC01','SEX','性别','女','男']
	</odin:griddata>		
	</odin:grid>
</tr>
</table>

<table border="0" id="myform3" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="460"></td>
    <td width="60" align="center"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table>  

</odin:base>
</body>
</html>

