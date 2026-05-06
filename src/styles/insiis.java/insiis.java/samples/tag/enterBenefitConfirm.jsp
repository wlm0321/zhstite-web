<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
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
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="基本信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="worker20" label="社保编码"/>   
	 <odin:textEdit property="worker18" label="单位编号"/>
	 <odin:textEdit property="worker21" label=""/>
   </tr>
   <tr> 
	  <odin:select property="h" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="证件号"></odin:select>
      <odin:textEdit property="xming1" label="姓名" /> 
      <odin:select property="g" editor="false" data="['1', '男'],['2', '女'],['3', '军官正'],['4', '其他证件']" label="性别"></odin:select>
   </tr>
   <tr>
     <odin:dateEdit property="birthday" label="出生日期" /> 
     <odin:dateEdit property="startdate" label="参加工作日期" />
     <odin:select property="f" editor="false" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="户口性质"></odin:select>
   </tr>
</table>
</odin:groupBox> 
<odin:groupBox title="业务数据">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:dateEdit property="rtdate" label="退休时间" />   
	 <odin:select property="j" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="特殊工种月数"></odin:select>
	 <odin:dateEdit property="enjoydate" label="待遇开始年月" /> 
   </tr>
   <tr> 
   <odin:select property="k" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="伤残等级"></odin:select>
   <odin:select property="l" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="医保类别"></odin:select>
   <odin:dateEdit property="birthday2" label="荣誉时间" />
   </tr>
   <tr> 
   <odin:select property="m" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="支付方式"></odin:select>
   <odin:select property="a" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="险种类型"></odin:select>
   <odin:select property="zjl5" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="荣誉类别"></odin:select>
   </tr>
   <tr> 
   <odin:select property="n" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="代发机构"></odin:select>
   <odin:select property="b" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="长期生活地"></odin:select>
   <odin:select property="c" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="社会化管理方式"></odin:select> 
   </tr>
   <tr> 
   <odin:textEdit property="worker016" label="累计缴费年限"/>
   <odin:textEdit property="worke" label="累计医保缴费年限"/>
   <odin:textEdit property="worker02" label="其中统帐前缴费年限"/>
   </tr>
   <tr> 
   <odin:textEdit property="worker05" label="个人专户储存额"/>
   <odin:textEdit property="worker06" label="离退休时账户总金额"/>
   <odin:textEdit property="worker07" label="补发月数"/>
   </tr>
   <tr> 
    <odin:textEdit property="worker014" label="邮政编码"/>
    <odin:select property="d" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="专业技术职务（身份）"></odin:select>
    <odin:select property="e" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="工人技术等级（级别）"></odin:select>
   </tr>
   <tr>              
   <odin:textEdit property="worker011" label="联系人电话"/>
   <odin:textEdit property="worker013" label="联系地址" colspan="4" style="width:92px"/>
   </tr>
   <tr>
   <odin:select property="o" editor="true" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']" label="特殊工种"></odin:select>
   <odin:textEdit property="worker021" label="特殊工种年限"/>
   </tr>
</table>
</odin:groupBox> 

</td>
</tr>
</table>
<odin:grid property="grid1" title="计算用中间参数" width="400" height="200">
<odin:gridDataModel>
  <odin:gridDataCol name="company" />
  <odin:gridDataCol name="price" type="float"/>
  <odin:gridDataCol name="change" type="float"/>
  <odin:gridDataCol name="lastChange" isLast="true"/>
</odin:gridDataModel>

<odin:gridColumnModel>
  <odin:gridColumn id="yes" header="参数编码" width="160" dataIndex="company" />
  <odin:gridColumn  header="参数名称" dataIndex="price" />
  <odin:gridColumn  dataIndex="参数值" />
  <odin:gridColumn  dataIndex="提示" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
         ['Wal-Mart Stores, Inc.',45.45,0.73,'9/1 12:00am']
</odin:griddata>		
</odin:grid>

<odin:grid property="grid" title="计算结果" width="300" height="200">
<odin:gridDataModel>
  <odin:gridDataCol name="company" />
  <odin:gridDataCol name="price" type="float"/>
  <odin:gridDataCol name="lastChange" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn id="yes" header="项目编号" width="100" dataIndex="company" />
  <odin:gridColumn  header="支付项目" dataIndex="price" />
  <odin:gridColumn  dataIndex="支付金额" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
         ['Stores, Inc.',45.10,'9/1 12:00am']
</odin:griddata>	
</odin:grid>
<input id="id" width="50">	
<table border="0" id="myform" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="460"></td>
    <td></td>
    <td width="80"><odin:button text="操作日志" handler ="doSave" /></td>
    <td width="60"><odin:button text="计算" handler ="doSave" /></td>
    <td width="60"><odin:button text="保存" handler ="doSave" /></td>
    <td width="60"><odin:button text="关闭" handler ="doSave" /></td>
   </tr>
</table>  

</odin:base>
</body>
</html>

