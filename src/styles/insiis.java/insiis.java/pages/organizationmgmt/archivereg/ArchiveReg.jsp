<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="a1" label="单位编号" disabled="true"/>  
				 <odin:textEdit property="a2" label="单位名称" colspan="4" size="" required="true"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="a3" label="邮政编码" />  
				 <odin:textEdit property="a4" label="单位地址" colspan="4" size=""/>
			   </tr>
			   <tr>
			     <odin:select property="a5" label="单位性质" data="['10', '企业'],['11', '乡镇企业'],['12', '原乡镇企业'],['20', '事业'],['21', '全额拨款事业单位']" width="144" required="true"/>  
				 <odin:select property="a6" label="经济类型" data="['100', '内资企业'],['110', '国有全资企业'],['120', '集体全资企业'],['130', '股份合作企业']" width="144" required="true"/>
				 <odin:textEdit property="a7" label="组织机构编码" required="true"/> 
			   </tr>	
			   <tr>
			     <odin:select property="a8" label="主管部门" data="['1', '市委办'],['2', '市委组织部'],['10', '市委老干部局'],['11', '市人大'],['12', '市政协']" width="144" required="true"/>  
				 <odin:select property="a9" label="隶属关系" data="['1', '中央'],['2', '省'],['3', '计划单列市'],['4', '市、地区']" width="144" required="true"/>
				 <odin:select property="a10" label="所属行业" data="['01', '农，林，牧，渔业'],['02', '采矿业'],['03', '制造业'],['4', '电力，燃气及水的生产和供应业']" width="144" required="true"/> 
			   </tr>
			   <tr>
			     <odin:select property="a11" label="单位分管员" data="['1', '张三'],['2', '李四'],['3', '王五']" width="144" required="true"/>  
				 <odin:select property="a12" label="税务机构编码" data="['1', '地税']" width="144" required="true"/>
				 <odin:textEdit property="a13" label="税务代码" required="true"/> 
			   </tr>	
			   <tr>
			     <odin:textEdit property="a14" label="登记证号码"  disabled="true"/>  
				 <odin:dateEdit property="a15_" label="登记证发放期" required="false"/>
				 <odin:textEdit property="a16" label="登记机构" /> 
			   </tr>
			   <tr>
			     <odin:select property="a17" label="乡镇街道" data="['1', '廿三里街道'],['2', '宾王路']" width="144" required="true"/>  
				 <odin:select property="a18" label="社区或村" data="['1', '新华社区'],['2', '义乌赤塘新村']" width="144" required="true"/>
			   </tr>			   		   
			</table>
		</odin:groupBox>
		<odin:groupBox title="工商执照信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:select property="a19" label="执照种类" data="['01', '企业法人营业执照'],['02', '中华人民共和国企业法人营业执照'],['03', '联合行医执照'],['04', '社会办医行医执照']" width="144"/>  
				 <odin:textEdit property="a20" label="执照号码" />
				 <odin:dateEdit property="a21" label="发照日期" /> 
			   </tr>
			   <tr>
			     <odin:dateEdit property="a22" label="有效日期"  />  
			   </tr>			   		   
			</table>
		</odin:groupBox> 
		<odin:groupBox title="批准成立信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="a23" label="批准单位"  />  
				 <odin:textEdit property="a24" label="批准文号" />
				 <odin:dateEdit property="a25" label="批准日期" /> 
			   </tr>		   		   
			</table>
		</odin:groupBox> 
		<odin:groupBox title="法人信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="a26" label="姓名"  required="true"/>  
				 <odin:textEdit property="a27" label="身份证" />
				 <odin:textEdit property="a28" label="电话" required="true"/> 
			   </tr>
			   <tr>
				 <odin:textEdit property="a29" label="手机" /> 
			   </tr>			   		   
			</table>
		</odin:groupBox> 
		<odin:groupBox title="缴费单位专管员">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="a30" label="姓名"  required="true"/>  
				 <odin:textEdit property="a31" label="专管员所在部门" />
				 <odin:textEdit property="a32" label="电话" required="true"/> 
			   </tr>
			   <tr>
				 <odin:textEdit property="a33" label="手机" /> 
				 <odin:textEdit property="a34" label="邮箱" colspan="4" size=""/> 
			   </tr>			   		   
			</table>
		</odin:groupBox> 				
     </td>
  </tr>
</table>


<table border="0" id="myform" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="520"></td>
    <td width="60" ><odin:button text="&nbsp清屏&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp增加分支机构&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp保存&nbsp" handler ="doSave" /></td>
    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
   </tr>
</table> 

</odin:base>
</body>
</html>

