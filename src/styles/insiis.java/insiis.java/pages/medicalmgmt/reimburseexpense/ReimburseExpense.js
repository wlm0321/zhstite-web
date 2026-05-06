
var yongduka;
var unchange;

function checkRetrieAdminAudit(response){
  var aac001=response.aac001;
  var aac003=response.aac003;
  
  var tzflag=document.all.tzflag.value;
  if(tzflag!="1"){
      yongduka=response.yongduka;
      if(MDParam.param1 =='0'||MDParam.param1 =='1'){  
        if(yongduka=='0'){
          alert("确定不用读卡？");
        }
      }
      var aka130=document.all.aka130.value;
    if(aka130=='17'||aka130=='27'){
      document.all.eke067.disabled=false;//因公出差
    }else{
      document.all.eke067.disabled=true;//因公出差
    }
    document.all('sakb020_combo').readOnly = false;  
    document.all('aka130_combo').readOnly = false;
    odin.setDateReadOnly("aae030",false);
    document.all.aae030.readOnly=false;
    odin.setDateReadOnly("aae031",false);
    document.all.aae031.readOnly=false;
    document.all('saka120_combo').readOnly = false;
    document.all('ake013_combo').readOnly = false;
    document.all('ekz013_combo').readOnly = false;
    document.all.eke067.disabled=false ;
    document.all('aae145_combo').readOnly = false; 
    document.all.aae006.readOnly=false;
    document.all.ake008.readOnly=false;     
    document.all.eke009.readOnly=false;  
        
    unchange="0";
    odin.formClear(document.ReiExpForm4);
    odin.ext.getCmp('grid1').store.removeAll();
    odin.ext.getCmp('grid2').store.removeAll();
    document.all.eke067.checked=false;//因公出差
    document.all.aaz217.value="1";
    document.all.aaz218.value="1";
    document.all.daying.value=0;
  
    //当职工医保时，先去判断该人员是否已做过受理，其他的跳过该判断
//    if(MDParam.param1 == '0'){
//      getywslInfo(aac001,getywslInfoSuccess,null);
//    }else if(MDParam.param1 == '2'){
//      getywslInfo(aac001,getywslInfoSuccess1,null);
//    }else if(MDParam.param1 == '25'){
  if(MDParam.param1=="53"){
    var mrriDTO = {};
    mrriDTO.aac001=aac001;
    getHandlingInfo(mrriDTO,getSuccess,null);
  } else {
      var mrriDTO = {};
      mrriDTO.aac001=aac001;
      mrriDTO.flag=MDParam.param1;
      checkPeople(mrriDTO,checkPeopleSuccess,null);
  }
//    }else{
//      alert("模块参数1为:"+MDParam.param1+"的模块方法未定义!");
//    }
  }
  else{
    if(document.all.aac001.value!=aac001){
      alert("请从初审页面选择记录进行试算");
      odin.reset();
      document.all.tzflag.value='0';
    }else{
      var aae031=document.all.aae031.value.toString().replace(/(-)/g,"");
      if(aae031==''||aae031==null){
        alert("请从初审页面选择记录进行试算");
        odin.formClear(document.ReiExpForm4);
        document.all.tzflag.value='0';
      }
      else{
        var person = {};
               person.aac001 = document.all.aac001.value;
                person.eae020 = document.all.eae020.value; //医保大险种
          person.aae031 = aae031;
        personSelected(person);
      }
    }
  }
  document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=response.eac001;;
  document.all.flag.value=MDParam.param1; //判断是 基本医疗 老办法 合保
//  document.all.tzflag.value='0';
}    

function getSuccess(response){
  if(response.data.list.length>0){
    var rs=window.showModalDialog(contextPath+"/pages/common/BusinessHandlingSelect.jsp",response.data.list,"help:no;status:no;dialogWidth:36;dialogHeight:23");
    if(rs){
      document.all.ekc001.value=rs.ekc001;
      document.all.aae044.value=rs.aae044;
      document.all.aaz107.value=rs.aaz107;
      odin.setSelectValue("sakb020",rs.aae044);
      odin.setSelectValue("ake013",rs.ake013);
      odin.setSelectValue("aae145",rs.aae145);
      odin.setSelectValue("aka130",rs.aka130);
      if(rs.aae030>0&&rs.aae031>0){
        yongduka='1';
      }
      else{
        yongduka='0';
      }
      filterAka078();
      //cl();
      if(rs.aae145=='51'){
        document.all.eke100.value=rs.eke100;
        document.all.aae006.value=rs.xgxx;
      }
      //获取人员已试算的记录
      var mrriDTO = {};
        mrriDTO.aac001=document.all.aac001.value;
        mrriDTO.aaz107=document.all.aaz107.value;
        mrriDTO.ekc001=document.all.ekc001.value;
        mrriDTO.flag='29';
      checkPeople(mrriDTO,checkPeopleSuccess,null);
    }
    else{
      alert("请选择受理记录");
      odin.reset();
    }
  }
  else{
    alert("该人员不存在受理信息");
    odin.reset();
  }
}

function getywslInfoSuccess(response){
  if(response.data.length <= 0){
    alert("该人员上月1号至今天都没有业务受理过，请先做报销业务受理模块");
    return false;
  }else {
    var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/reimburseexpense/HearInfoSelect.jsp",response.data,"help:no;status:no;dialogWidth:36;dialogHeight:23");
    if(rs){
      document.all.aae610.value =rs.aae610;
      odin.setSelectValue("aae145",rs.aae145);
      document.all.aae006.value =rs.xgxx;
      odin.setSelectValue("ake013",rs.ake013);
      
      document.all.aae044.value=rs.aae044;   
      document.all.aaz107.value=rs.aaz107;
      odin.setSelectValue("sakb020",rs.aae044);
      
    }
  }
  var mrriDTO = {};
  var aac001=document.all.aac001.value;
  mrriDTO.aac001=aac001;
  mrriDTO.flag=MDParam.param1;
  checkPeople(mrriDTO,checkPeopleSuccess,null);
}
function getywslInfoSuccess1(response){//零星报销业务老办法
  if(response.data.length <= 0){
    alert("该人员上月1号至今天都没有业务受理过，请先做报销业务受理模块");
    return false;
  }else {
    var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/reimburseexpense/HearInfoSelect.jsp",response.data,"help:no;status:no;dialogWidth:36;dialogHeight:23");
    if(rs){
      document.all.aae610.value =rs.aae610;
      odin.setSelectValue("aae145",rs.aae145);
      document.all.aae006.value =rs.xgxx;
      odin.setSelectValue("ake013",rs.ake013);
      
      document.all.aae044.value=rs.aae044;   
      document.all.aaz107.value=rs.aaz107;
    //  alert(document.all.aaz107.value);
      odin.setSelectValue("sakb020",rs.aae044);
      
    }
  }
      var mrriDTO = {};
      var aac001=document.all.aac001.value;
      
      mrriDTO.aac001=aac001;
      mrriDTO.flag=MDParam.param1;
      checkPeople(mrriDTO,checkPeopleSuccess,null);
}   
    function checkPeopleSuccess(response){
      if(response.data.queryList.length>0){
         if(!confirm("该人员有审核未通过的报销信息！"+"\n"+"执行修改点 “确定”")){
            return;
        }
        var rs=window.showModalDialog(contextPath+"/pages/common/ReimburseSelect.jsp",response.data.queryList,"help:no;status:no;dialogWidth:36;dialogHeight:23");
      if(rs){
        document.all.aaz217.value=rs.aaz217;
        document.all.aaz218.value=rs.aaz218;
        document.all.eae020.value=rs.eae020;
//        document.all.aae031.value.toString().replace(/(-)/g,"");
         var person = {};
               person.aac001 = document.all.aac001.value;
                person.eae020 = rs.eae020; //医保大险种
          person.aae031 = rs.aae031.replace(/(-)/g,"");
        personSelected(person);
        var aaz217=document.all.aaz217.value;
        if(aaz217!=""){
//          alert(aaz217);
            findRegInfo(aaz217,findRegInfoSuccess,null);
        }
      }
        }
        if(MDParam.param1=="1"){
          odin.setSelectValue("aae145",'21');
        }
        if(MDParam.param1=="2"){
          odin.setSelectValue("aka130",'12');
          odin.setSelectValue("ake013",'8');
          //odin.setSelectValue("aae145",'21');
          filterAka078();
          odin.setSelectValue("saka120",'9001');
          document.all.aae030.value=SysParam.sysdate.format('Y-m-d');
          document.all.aae031.value=SysParam.sysdate.format('Y-m-d');
          //cl();
           var start1=document.all.aae031.value;
        var startDate=document.all.aae030.value;
      var endDate=document.all.aae031.value;
      var aac001=document.all.aac001.value;
       var aae031=document.all.aae031.value;
       document.all.jbbm.value='9001';
       document.all.aka121.value='心血管疾病';
        document.all.flag.value=MDParam.param1;
      var mrriDTO = {};
        mrriDTO.aac001=document.all.aac001.value;
          mrriDTO.aae031=document.all.aae031.value;
          mrriDTO.aae030=document.all.aae030.value;
          mrriDTO.flag=document.all.flag.value;
         //医疗待遇已经当前人员的待遇
        queryQualification(mrriDTO,queryQualificationSuccess,fail); 
        }
  }
  
  function findRegInfoSuccess(response){
    var grid2 = Ext.getCmp('grid2');
      grid2.show();
    var mygroupBox = Ext.getCmp('mygroupBox');
      mygroupBox.show();
  
         document.all.aaz217.value=response.data.aaz217;
         document.all.aaz216.value=response.data.aaz216;
        document.all.aaz267.value=response.data.aaz267;//医疗待遇申请ID
        document.all.akc021.value=response.data.akc021;//医疗人员类别
        odin.setSelectValue("ake013",response.data.ake013);
    document.all.aae030.value=response.data.aae030;
    document.all.aae031.value=response.data.aae031;
    odin.setSelectValue("aka130",response.data.aka130);
     odin.setSelectValue("saka120",response.data.ekc005); //入院疾病名称
        document.all.jbbm.value=response.data.akc196; //疾病编码
        document.all.aka121.value=response.data.ekc005　;//入院疾病名称
    odin.setSelectValue("sakb020",response.data.aae044);
        document.all.aae044.value=response.data.aae044;
        document.all.aaz107.value=response.data.aaz107;
    document.all.aka078.value=response.data.aka078;//1：门诊；2：住院
    document.all.ake002.value=response.data.ake002;//社保目录名称
    document.all.aaz231.value=response.data.aaz231;//社保目录ID
    document.all.ake008.value=response.data.ake008;//发票张数(报销用)
    document.all.eke052.value=response.data.eke052;//自费费用
    document.all.ake013.value=response.data.ake013;//报销原因
    odin.setSelectValue("ekz013",response.data.ekz013);//出院原因
    document.all.eke009.value=response.data.eke009;//发票号码
    document.all.ake008.value=response.data.ake008;//发票张数(报销用)
        document.all.ekc001.value=response.data.ekc001;//受理单号
   
       odin.setSelectValue("aae145",response.data.aae145);
//       if((response.data.aae145=='51' || response.data.aae145=='11') &&response.data.eke100>0){
         document.all.eke100.value=response.data.eke100;
         document.all.aae006.value=response.data.aae006;
	     document.all.aaz308_7200.value=response.data.aaz308_7200;
	     document.all.akc190.value=response.data.akc190;
//       }
//       else{
//         document.all.eke100.value='';
//         document.all.aae006.value='';
//       }
       
      if(response.data.eke067==1){ 
      document.all.eke067.checked=true;//因公出差 
    }
      else{
            document.all.eke067.checked=false;
        }

    var aaz217=document.all.aaz217.value;
    var aae030=document.all.aae030.value;
    var aae031=document.all.aae031.value;
    var akc021=document.all.akc021.value;
    if(document.all.tzflag.value=="1"){
      var person = {};
             person.aac001 = document.all.aac001.value;
              person.eae020 = document.all.eae020.value; //医保大险种
        person.aae031 = aae031.replace(/(-)/g,"");
      personSelected(person);  
    }
    var qemDTO = {};
      qemDTO.aaz217=aaz217;
      qemDTO.aae030=aae030;
      qemDTO.aae031=aae031;
      qemDTO.akc021=akc021;
    //查找药品信息 kci4
    findRecListInfo(qemDTO,findRecListInfoInfoSuccess,null);
  }
  
  function findRecListInfoInfoSuccess(response){
    var grid1Store=Ext.getCmp("grid1").store;
      var grid1Data=new Array(response.data.length);
      for(var i=0;i<response.data.length;i++){
        grid1Data[i]=new Ext.data.Record({});
        grid1Data[i].data.aka020=response.data[i].ake006; //拼音助计符   社保目录名称 
        grid1Data[i].data.gj=response.data[i].gj; 
        grid1Data[i].data.aka074=response.data[i].aka074;  //规格
        grid1Data[i].data.aka052=response.data[i].aka067; //单位   药品剂量单位
        grid1Data[i].data.aka068=response.data[i].aka068;  //标准价格 
        grid1Data[i].data.akc226=response.data[i].akc226;  //数量
        grid1Data[i].data.eke056=response.data[i].eke056;  
        grid1Data[i].data.aae019=response.data[i].aae019;  //金额
        grid1Data[i].data.djxe=response.data[i].djxe;      //单价限额
        grid1Data[i].data.zfbl=response.data[i].zfbl;     //自负比例
        grid1Data[i].data.zffy=response.data[i].zffy;     //自负金额
        grid1Data[i].data.eke010=response.data[i].eke010; //使用对象
        grid1Data[i].data.aka070=response.data[i].aka070; //剂型
        grid1Data[i].data.eke022=response.data[i].eke022; //合计自负费用
        grid1Data[i].data.akc268=response.data[i].akc268; //超限价自付金额
        grid1Data[i].data.aaz231=response.data[i].aaz231;//社保目录ID
        grid1Data[i].data.aka063=response.data[i].aka063;//药品收费类别
        grid1Data[i].data.aka065=response.data[i].aka065;//收费项目等级
        grid1Data[i].data.ake003=response.data[i].ake003;
        grid1Data[i].data.ake007=response.data[i].ake007;//费用发生日期
        grid1Data[i].data.eke057=response.data[i].eke057;
        grid1Data[i].data.aaz213=response.data[i].aaz213;
        //嘉兴新加
        grid1Data[i].data.ake001=response.data[i].ake001; //社保目录编码
        grid1Data[i].data.aae013=response.data[i].aae013; //备注
        //20200303
        grid1Data[i].data.eke009=response.data[i].eke009; //发票号
        
        grid1Data[i].data.aka069=response.data[i].aka069; //自负比例
        
        grid1Data[i].data.费用分组=0;
      }      
      grid1Store.removeAll();
      grid1Store.add(grid1Data);
  
    var aaz217=document.all.aaz217.value;
     //kci8  基金分段信息表
    findPayListInfo(aaz217,findPayListInfoSuccess,null);
  }
  
  function findPayListInfoSuccess(response){
    var grid2Store=Ext.getCmp("grid2").store;
      var grid2Data=new Array(response.data.length);
      for(var i=0;i<response.data.length;i++){
        grid2Data[i]=new Ext.data.Record({});
        grid2Data[i].data.eke034=response.data[i].eke034;
        grid2Data[i].data.eka014=response.data[i].eka014;
        grid2Data[i].data.eke031=response.data[i].eke031;
        grid2Data[i].data.eke032=response.data[i].eke032;
        grid2Data[i].data.aae185=response.data[i].aae185;
        if(response.data[i].eka014==21){  //如果是职工自费 eka014==21 放grzf  列  其他情况 放自负
        var grzf=odin.round((response.data[i].eke031-response.data[i].eke032),2);
          grid2Data[i].data.grzf=grzf;
        }else{
          var grzfu=odin.round((response.data[i].eke031-response.data[i].eke032),2);
          grid2Data[i].data.grzfu=grzfu;
        }
        grid2Data[i].data.aae013=response.data[i].aae013;    
      }      
      grid2Store.removeAll();
      grid2Store.add(grid2Data);
      var aaz217=document.all.aaz217.value;
    findAcountInfo(aaz217,findAcountInfoSuccess,null);
  }
  
  function findAcountInfoSuccess(response){
  
    var akb081 = 0;
    var elc007 = 0;
    var eke060 = 0;
    var akc253 = 0;
    var akc264 = 0;
    var aka151 = 0;
    var eke020 = 0;
    var ake034 = 0;
    var ake036 = 0;
    var ake039 = 0;
    var ake029 = 0;
    var ake035 = 0;
    var ake026 = 0;
    var ake043 = 0;
    var ake032 = 0;
    var eke024 = 0;
    var elc007 = 0;
    var ekb066 = 0;
    var ekb065 = 0;
    var sbzf = 0;
    var akb067=0;
    var eke048=0;
    var eke046=0;
    var eke045=0;
    var aae013="";
    var eke113=0;
    var eke133 =0;
    var eke134 =0;
    var eke135 =0;
    var dbzf = 0;
    var ake046 = 0;
    for(var i=0;i<response.data.kci5List1.length;i++){
        akb081 = akb081 +response.data.kci5List1[i].akb081;
        elc007 = elc007 +response.data.kci5List1[i].elc007;
        eke060 = eke060 +response.data.kci5List1[i].eke060;
        akc264 = akc264 +response.data.kci5List1[i].akc264;
        akc253 = akc253 +response.data.kci5List1[i].akc253;
        aka151 = aka151 +response.data.kci5List1[i].aka151;
        eke020 = eke020 +response.data.kci5List1[i].eke020;
        ake034 = ake034+response.data.kci5List1[i].ake034;
        ake036 = ake036+response.data.kci5List1[i].ake036;
        ake039 = ake039+response.data.kci5List1[i].ake039;
        ake029 = ake029+response.data.kci5List1[i].ake029;
        ake035 = ake035+response.data.kci5List1[i].ake035;
        ake026 =ake026+response.data.kci5List1[i].ake026;
        ake043 = ake043+response.data.kci5List1[i].ake043;
        ake032 = ake032+response.data.kci5List1[i].ake032;
        eke024 = eke024+response.data.kci5List1[i].eke024;
        eke133 = eke133+response.data.kci5List1[i].eke133;
        eke134 = eke134+response.data.kci5List1[i].eke134;
        eke135 = eke135+response.data.kci5List1[i].eke135;
        sbzf = odin.round(elc007-ake029-eke133-eke134-eke135,2);
        dbzf = eke133+eke134+eke135;
        ekb066 = ekb066+response.data.kci5List1[i].ekb066;
        ekb065 = ekb065+response.data.kci5List1[i].ekb065;
        akb067 = akb067+response.data.kci5List1[i].akb067;
        eke048 = eke048+response.data.kci5List1[i].eke048;
        eke046 = eke046+response.data.kci5List1[i].eke046;
        eke045 = eke045+response.data.kci5List1[i].eke045;
        aae013 = response.data.kci5List1[i].aae013;
        eke113 = response.data.kci5List1[i].eke113;
        ake046 = ake046+response.data.kci5List1[i].ake046;
      }
      document.all.akb081.value=akb081; 
      document.all.eke060.value=eke060;
      document.all.akc253.value=akc253;
      document.all.akc264.value=akc264;
      document.all.aka151.value=aka151;
      document.all.eke020.value=eke020;
    document.all.ake034.value = ake034;
    document.all.ake036.value = ake036;
    document.all.ake039.value = ake039;
    document.all.ake029.value = ake029;
    document.all.ake035.value = ake035;
    document.all.ake026.value = ake026;
    document.all.ake043.value = ake043;
    document.all.ake032.value = ake032;
    document.all.eke024.value = eke024;
    document.all.ekb066.value = ekb066;
    document.all.ekb065.value = ekb065;
    document.all.sbzf.value = sbzf;
    document.all.akb067.value = akb067;
    document.all.eke048.value = eke048;
    document.all.eke046.value = eke046;
    document.all.eke045.value = eke045;
    document.all.eke133.value = dbzf;
    document.all.ake046.value = ake046;
      
    if(document.all.aka130.value=='23'){
      aae013=aae013.toString();
      eke113 = aae013.substring(8,aae013.length-1);
    }
    document.all.eke113.value = eke113;
  }

  function filterAka078(){
    if(unchange=='1'){
      document.all.aae030.value="";
      document.all.aae031.value="";
    }
     //点报销类型时触发
       var aka130=document.all.aka130.value;
    if(aka130=='17'||aka130=='27'){
      document.all.eke067.disabled=false;//因公出差
    }else{
      document.all.eke067.disabled=true;//因公出差
    }
      if(aka130=='31'||aka130=='32'){
         //二乙补助    劳模补助
        odin.setDateReadOnly("aae031",false);
        document.all.aae031.readOnly=false;
        document.all.aka078.value="0"; //报销类型     
        return; 
      }
      else if(aka130=='11'||aka130=='12'||aka130=='13'||aka130=='14'|| aka130=='15' || aka130=='18'){
       //医疗挂号 普通门诊    转院门诊    药店购药                门诊规定病 
         if(document.all.aac001.value==""){
           document.all.aka130.value==""
          alert("请先选择人员");
          return;
        }  
         document.getElementById("div_table").style.display="block";
         document.all.aka078.value="1";//门诊
         return;
      }
      else{
        odin.setDateReadOnly("aae031",false);
        document.all.aae031.readOnly=false;
            document.all.aae031.value="";
            document.all.aae030.value="";
      document.all.aka078.value="2";//报销类型 
    }
  }
  
  function fail(response){
     odin.showErrorMessage(response);
     document.all.aae031.value="";
        document.all.aae030.value="";
  }

  function doTab1(obj){
    if(window.event.keyCode == "0x09"){
      time(obj);
    }
     }
     
  function time(obj){   
    var start1=document.all.aae030.value;
    if(controlDate(obj,start1.length)==false){
          document.all.aae030.value="";
         }
       var startDate=document.all.aae030.value;
       var date=SysParam.sysdate;
       var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
       var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
       var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
       if((startDate!="")&&(startDate>sysdate)){
      alert("不能大于今天!");
      document.all.aae030.value="";
    }
    if(document.all.aae031.value.replace(/(^\s*)|(\s*$)/g, "").length>1){
      queryQualification1(obj);
    }
  }
   

  function doTab(obj){
    if(window.event.keyCode == "0x09"){
      queryQualification1(obj);
    }
  }

  function queryQualification1(obj){
    var start1=document.all.aae031.value;
    if(controlDate(obj,start1.length)==false){
        document.all.aae031.value="";
    }
    if(MDParam.param1=="53"){
    	document.all.aae030.value=start1;
    }
    var startDate=document.all.aae030.value;
    var endDate=document.all.aae031.value;
    var date=SysParam.sysdate;
    var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
    var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
    var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
    if((endDate!="")&&(endDate>sysdate)){
      alert("不能大于今天");
      document.all.aae031.value="";
      return;
    }
    if((startDate!="")&&(endDate!="")&&(startDate>endDate)){
      alert("结束时间不能小于开始时间!");
      document.all.aae031.value="";
      return;
    }
    if(document.all.aac001.value==""){
      alert("请先选择人员!");
      return;
    }
    var aac001=document.all.aac001.value;
    var aae031=document.all.aae031.value;
     
    var mrriDTO = {};
      mrriDTO.aac001=document.all.aac001.value;
        mrriDTO.aae031=document.all.aae031.value;
        mrriDTO.aae030=document.all.aae030.value;
        document.all.flag.value=MDParam.param1;
        mrriDTO.flag=document.all.flag.value;
      queryQualification(mrriDTO,queryQualificationSuccess,fail);
  }


  function queryQualificationSuccess(response){
    var person = {};
      person.aac001 = document.all.aac001.value;
      person.eae020 = document.all.eae020.value;
      person.aae031 = document.all.aae030.value.toString().replace(/(-)/g,"");
      if(MDParam.param1!="53"){
	    personSelected(person);
      }
//      if(response.data.flaglbf !=1 && response.data.flagjbyl !=1&&response.data.flagdt!=1  ){
//      alert("该人员没有参加该险种医疗，不能报销");
//       document.all.aae031.value="";
//        return;
//    }
     if(response.data.yldyflag!=1){
      alert("该人员就诊期间内有跨待遇或有医疗中断记录");
      document.all.aae031.value="";
      return;
    }
    if(response.data.kydto!=null&&response.data.kydto!=''){
      var key=response.data.kydto.key;
      var value=response.data.kydto.value;
       if(key!='9'){//白名单不用提示
        alert("该人员已列入了"+value+"，请注意");
        if(key=='5'){//黑名单人员不能报销
          document.all.aae031.value="";
        }
        return;
       }
    }
    if(response.data.blackflag=='3'){
      alert("单位为非正常户，待遇暂停");
      document.all.aae031.value="";
      return;
    }
      document.all.akc021.value=response.data.akc021;
      document.all.eae020.value=response.data.eae020;
      var aka130=document.all.aka130.value;
      var aac001=document.all.aac001.value;
      var aae031=document.all.aae031.value;
      var aae030=document.all.aae030.value;
      var qemDTO = {};
        qemDTO.aka130=aka130;
        qemDTO.aac001=aac001;
        qemDTO.aae031=aae031;
        qemDTO.aae030=aae030;
    checkMedReiReg(qemDTO,checkMedReiRegSuccess,null);
  }

    
  function checkMedReiRegSuccess(response){
    if(response.data.flag=='-1'){
      alert("不存在有效转院登记记录");
      document.all.aae031.value="";
      return;
    }else if(response.data.flag==0&&response.data.list.length>0){
         document.all.aae044.value=response.data.list[0][1];
         document.all.aaz107.value=response.data.list[0][0];
         odin.setSelectValue("sakb020",response.data.list[0][1]);
    }
      if(response.data.espflag=='-1') {
        alert("不存在有效规定病登记记录");
      document.all.aae031.value="";
      return;
      }
      if(response.data.bedflag=='-1') {
        alert("不存在有效家庭病床登记记录");
      document.all.aae031.value="";
      return;
      }
      if(response.data.bedflag=='0' || response.data.espflag=='0'){//存在特殊病 家庭病床登记
        document.all.aae044.value=response.data.list[0][3];
      document.all.aaz107.value=response.data.list[0][2];
        odin.setSelectValue("sakb020",response.data.list[0][3]);
            document.all.jbbm.value=response.data.list[0][0];
        document.all.aka121.value=response.data.list[0][1]; 
          odin.setSelectValue("saka120",response.data.list[0][1]);    
      }
      if(response.data.flag5=='0'&&MDParam.param1=="2"){
        odin.setSelectValue("aae145",'21');
        document.all.aae006.value="";
      }
    }
  
  function getInfo1(record,index){
    document.all.aae044.value=record.get('value');
    document.all.aaz107.value=record.get('key');
     odin.setSelectValue("sakb020",record.get('value'));  
  }
  function openHospitalInfoCommonQuery(){
    if(unchange=='1')  {
      return;
    }
        var aac001=document.all.aac001.value;
        var aka130=document.all.aka130.value;
        var aae031=document.all.aae031.value;
        var aae030=document.all.aae030.value;
        
        if(aae031.replace(/(^\s*)|(\s*$)/g, "").length<1||document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
          alert('请先选择时间!');
          return;
        }
    if(aka130.replace(/(^\s*)|(\s*$)/g, "").length<1){
          alert('请先选择报销类型!');
          return;
        }
    var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&d="+aae031+"&e="+aae030+"&k=1" ,null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");  
    if(rs){
      document.all.aae044.value=rs.aae044;   
      document.all.aaz107.value=rs.aaz107;
      odin.setSelectValue("sakb020",rs.aae044);
    }  
  }
  
  function getInfo(record,index){ 
    document.all.jbbm.value=record.get('key');
    document.all.aka121.value=record.get('value');  
  }

    function getMedicineById1(record,index){
      var aac001=document.all.aac001.value;
      var akc021=document.all.akc021.value;
      var eae020=document.all.eae020.value;
      var aka130=document.all.aka130.value;
      var aae031=document.all.aae031.value;
      var aaz107=document.all.aaz107.value;
       var aae030=document.all.aae030.value;
      var jbbm=document.all.jbbm.value;
      var ake002;
      ake002=record.data.ake002;   
      document.all.ake002.value=ake002;
      var eiDTO = {};
        eiDTO.jbbm=document.all.jbbm.value;
        eiDTO.aac001=document.all.aac001.value;
        eiDTO.akc021=document.all.akc021.value;
        eiDTO.eae020=document.all.eae020.value;
        if(eiDTO.eae020=='25'){
          eiDTO.aae140='25';
        }
        else{
          eiDTO.aae140='20';
        }
        eiDTO.aka130=document.all.aka130.value;
        eiDTO.aaz107=document.all.aaz107.value;
        eiDTO.aae031=document.all.aae031.value;
        eiDTO.aae030=document.all.aae030.value;
        eiDTO.ake001=record.data.ake001;
        eiDTO.ake003=record.data.ake003;
      getMedicineById(eiDTO,getMedicineByIdSuccess,'');
    }
    
    function getMedicineById2(ake001,ake002,ake003){
      var aac001=document.all.aac001.value;
      var akc021=document.all.akc021.value;
      var eae020=document.all.eae020.value;
      var aka130=document.all.aka130.value;
      var aae031=document.all.aae031.value;
      var aaz107=document.all.aaz107.value;
       var aae030=document.all.aae030.value;
      var jbbm=document.all.jbbm.value;
       
      document.all.ake002.value=ake002;
      var eiDTO = {};
        eiDTO.jbbm=document.all.jbbm.value;
        eiDTO.aac001=document.all.aac001.value;
        eiDTO.akc021=document.all.akc021.value;
        eiDTO.eae020=document.all.eae020.value;
        if(eiDTO.eae020=='25'){
          eiDTO.aae140='25';
        }
        else{
          eiDTO.aae140='20';
        }
        eiDTO.aka130=document.all.aka130.value;
        eiDTO.aaz107=document.all.aaz107.value;
        eiDTO.aae031=document.all.aae031.value;
        eiDTO.aae030=document.all.aae030.value;
        eiDTO.ake001=ake001;
        eiDTO.ake003=ake003;
      getMedicineById(eiDTO,getMedicineByIdSuccess,'');
    } 
    
    function getMedicineByIdSuccess(response){
       var kc24ListStore=Ext.getCmp("grid1").store.data;
       var kc24ListData=response.data;
       var ake004=response.data.ake004;
       var rowItem=kc24ListStore.itemAt(document.all.rowId.value);
         rowItem.beginEdit();
         rowItem.set('aka020',document.all.ake002.value);
         rowItem.set('ake001',response.data.ake001);
        rowItem.set('aka074',response.data.aka074);
        rowItem.set('aka052',response.data.aka052);
        rowItem.set('aka068',response.data.aka068);
        rowItem.set('zfbl',response.data.aka069);
           rowItem.set('aka069',response.data.aka069);
        rowItem.set('aaz231',response.data.aaz231);
        rowItem.set('djxe',response.data.djxe);
        rowItem.set('eke010',response.data.eke010);
        rowItem.set('aae019',0);
        rowItem.set('aae013',"");
        rowItem.set('aka063',response.data.aka063);
        rowItem.set('aka065',response.data.aka065);  
        rowItem.set('aka0651',response.data.aka065);  
        rowItem.set('ake003',response.data.ake003);
        rowItem.set('aka070',response.data.aka070);
        rowItem.set('eke023',0);
        rowItem.set('eke024',0);
        rowItem.set('费用分组',0);
         if(MDParam.param1=="2"){
           rowItem.set('akc226',1);
         }    
      rowItem.endEdit();
    }
    
    function queryExpItem1(e){
      var kc24ListStore=Ext.getCmp("grid1").store.data;
      var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var length = grid.store.data.length;
        if((row+1) == length){
          if(field=='aae013'){
            var aae031=document.all.aae031.value;
          var date1 = aae031;
        var yy = date1.toString().substr(0,4);
        var mm= date1.toString().substr(5,2);
        var dd= date1.toString().substr(8,2);
        var sysdate=yy+mm+dd;
            odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,eke057:'',eke056:1,akc268:'',eke022:'',aae013:'',eke009:'',费用分组:0});
            }
            if(field=='akc226'){//数量
            var aae031=document.all.aae031.value;
          var date1 = aae031;
        var yy = date1.toString().substr(0,4);
        var mm= date1.toString().substr(5,2);
        var dd= date1.toString().substr(8,2);
        var sysdate=yy+mm+dd;
            odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,eke057:'',eke056:1,akc268:'',eke022:'',aae013:'',eke009:'',费用分组:0});
            }
        }
        var ake001 = rowData.get('ake001');
        var aka068 = rowData.get('aka068'); //标准价格  
        var akc226 = rowData.get('akc226');  //数量
        var aae019 = odin.round(aka068*akc226,4);
        rowData.set('aae019',aae019); 
        var eae020=document.all.eae020.value;
        
        var aae031=document.all.aae031.value.toString().replace(/(-)/g,""); //2021年开始居民参照职工
       //合保cl开头的材料单价200以下，全部自负0%;单价在200元以上的，国产和合资材料自费10%，进口自费20%。
       //职保cl开头J结尾的进口材料200以上自负20%，200以下自负0%
       if (aae031 <20210101){
        if(ake001.substring(0,2).toLowerCase()=="cl"){
          if(aka068 > 200){
            if(ake001.charAt(ake001.length-1).toLowerCase()=="j"){
                 rowData.set('zfbl',0.2);
          }
          else if(eae020=='25'){
                 rowData.set('zfbl',0.1);
          }
          else{
                 rowData.set('zfbl',rowData.get('aka069'));
          }
          }
          else{
            if(eae020=='25'){
               rowData.set('zfbl',0);
               }
               else if(ake001.charAt(ake001.length-1).toLowerCase()=="j"){
                 rowData.set('zfbl',0);
               }
               else{
                 rowData.set('zfbl',rowData.get('aka069'));
               }
          }
        }
       }else{
         if(ake001.substring(0,2).toLowerCase()=="cl"){
          if(aka068 > 200){
            if(ake001.charAt(ake001.length-1).toLowerCase()=="j"){
                 rowData.set('zfbl',0.2);
             }else{
                 rowData.set('zfbl',rowData.get('aka069'));
             }
          }else{
               rowData.set('zfbl',0);
          }
        }
        }
        var zfbl = rowData.get('zfbl'); 
        var djxe = rowData.get('djxe');
        if(field=='akc226'||field=='aka068' ){//数量 标准价格
            if(akc226<0||aka068<0){
              alert("请输入正确单价/数量");
              return;
            }
            var zffy_d = odin.round((aka068*zfbl),4);
          rowData.set('zffy',zffy_d*akc226);
          if((aka068-zffy_d)>djxe&&djxe>0){
            rowData.set('akc268',(aka068-zffy_d-djxe)*akc226);
          }
          else{
            rowData.set('akc268',0);
          }
          var zffy = rowData.get('zffy'); 
          var akc268 = rowData.get('akc268');
          rowData.set('eke022',zffy+akc268);
      }
         //20200303 发票号码
          var eke009 = rowData.get('eke009'); 
          if(eke009!=null&&eke009!=""){
          var aac001 = document.all.aac001.value;
          var sql=" Select Count(1) num  From Kc25 a, Kc22 b Where a.Aaz216 = b.Aaz216  And a.Aac001 = "+aac001+" And a.Aka077 = '0'  And b.Eke009 = '"+eke009+"'";
          var params = {};
            params.querySQL = sql;
            params.sqlType = "SQL";
            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
            var data = odin.ext.decode(req.responseText).data.data; 
        	if(data[0].num >0){
            	alert("该发票号码存在报销记录请核对");	
            	rowData.set('eke009','');	 
    		} 
         } 
  }
  function getRow(e){
    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var length = grid.store.data.length;
        document.all.rowId.value=row;
        if(field=='eke022'){ 
          rowData.set('eke022','');
        }
  }
 
  function save(){
    if(document.all.tzflag.value!='1'&&MDParam.param1 !='53'){
      alert('请从初审页面选择记录进行试算');
      return;
    }
    if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
      alert("请先选择医院");
      return;
    }
    if(document.all.jbbm.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
      alert("请先选择疾病");
      return;
    }
    var grid2 = Ext.getCmp('grid2');
    grid2.show();
    var mygroupBox = Ext.getCmp('mygroupBox');
    mygroupBox.show();
    if(odin.getGridJsonData("grid1")==null){
      alert("请先选择明细!");
      return;
    }  
    var aka130=document.all.aka130.value;
    var aae030=document.all.aae030.value;
    var aae031=document.all.aae031.value;  
    var aka120=document.all.aka120.value;  
    var jbbm=document.all.jbbm.value;  
    var akb020=document.all.akb020.value;  
    var akc190=document.all.akc190.value;
    var ake023=document.all.ake023.value;
    var ekz013=document.all.ekz013.value;
    var ake008=document.all.ake008.value;
    var akc021=document.all.akc021.value;
    var aac001=document.all.aac001.value;
    var ake002=document.all.ake002.value;
    var aaz231=document.all.aaz231.value;
    var aaz107=document.all.aaz107.value;
    var aaz217=document.all.aaz217.value;
    var aaz218=document.all.aaz218.value;
    var aka078=document.all.aka078.value;
    var aaz216=document.all.aaz216.value;
    var ake020=document.all.ake020.value;
    var aae044=document.all.aae044.value;
    var aaz267=document.all.aaz267.value;
    var aaz218=document.all.aaz218.value;
    var eke113=document.all.eke113.value;
    if(eke113==0||eke113==null){
      eke113 = 0;
    }
     if(document.all.eke067.checked==true){ //因公出差标志
       document.all.prepayFlag.value="1"  //因公出差标志
     }else{
           document.all.prepayFlag.value="0";
         }
    var grid1Data=odin.getGridJsonData("grid1");  
    var mrriDTO={};
      mrriDTO.aka130=aka130;
      mrriDTO.aae030=aae030;
      mrriDTO.aae031=aae031;
      mrriDTO.aka120=aka120;
      mrriDTO.jbbm=jbbm;
      mrriDTO.akb020=akb020;
      mrriDTO.akc190=akc190;
      mrriDTO.ake023=ake023;
      mrriDTO.ekz013=ekz013;
      mrriDTO.ake008=ake008;
      mrriDTO.akc021=akc021;
      mrriDTO.aae145=document.all.aae145.value;
      mrriDTO.eke067=document.all.prepayFlag.value;
      mrriDTO.aac001=aac001;
      mrriDTO.ake002=ake002;
      mrriDTO.aaz231=aaz231;
      mrriDTO.eae020=document.all.eae020.value;
      mrriDTO.aaz107=aaz107;
      mrriDTO.aae044=document.all.aae044.value;
      mrriDTO.aaz217=aaz217;
      mrriDTO.aaz218=aaz218;
      mrriDTO.eke082=document.all.eke082.value;
      mrriDTO.eke052=document.all.eke052.value
      mrriDTO.aka078=aka078;
      mrriDTO.aaz216=aaz216;
      mrriDTO.ake020=ake020;
      mrriDTO.aaz267=aaz267;
      mrriDTO.grid1Data=grid1Data;
      mrriDTO.ekc005=document.all.aka121.value;
      mrriDTO.akc196=document.all.jbbm.value;
      mrriDTO.eke009=document.all.eke009.value;
      mrriDTO.ake013=document.all.ake013.value;
      mrriDTO.eke113=eke113;
      mrriDTO.ekc001=document.all.ekc001.value;
      mrriDTO.eke100=document.all.eke100.value;
	  mrriDTO.aaz308_7200=document.all.aaz308_7200.value;
    saveMedExpInf(mrriDTO,doSuccess,null);   
   
  }

  function doSuccess(response){
    var grid2Store=Ext.getCmp("grid2").store;
    var akb081 = 0;
    var eke060 = 0;
    var ake051 = 0;
    var akc264 = 0;
    var aka151 = 0;
    var eke020 = 0;
    var akc228 = 0;
    var elc007 = 0;
    var akb067 = 0;
      var grid2Data=new Array(response.data.queryList.length);
      for(var i=0;i<response.data.queryList.length;i++){
        grid2Data[i]=new Ext.data.Record({});
        grid2Data[i].data.eke034=response.data.queryList[i].eke034;
        grid2Data[i].data.eka014=response.data.queryList[i].eka014;
        grid2Data[i].data.eke031=response.data.queryList[i].eke031;
        grid2Data[i].data.eke032=response.data.queryList[i].eke032;
        grid2Data[i].data.aae185=response.data.queryList[i].aae185;
        grid2Data[i].data.aae013=response.data.queryList[i].aae013;  
        if(response.data.queryList[i].eka014==21){
        var grzf=odin.round((response.data.queryList[i].eke031-response.data.queryList[i].eke032),2);
          grid2Data[i].data.grzf=grzf;
        }else{
          var grzfu=  odin.round((response.data.queryList[i].eke031-response.data.queryList[i].eke032),2);
          grid2Data[i].data.grzfu=grzfu;
        }
      }  
      grid2Store.removeAll();
      document.all.aaz217.value=response.data.aaz217;
      document.all.aaz216.value=response.data.aaz216;  
      document.all.aaz218.value=response.data.aaz218;  
      grid2Store.add(grid2Data);
      findAcountInfoSuccess(response);
      alert("试算完成");
      document.all.jisuan.value = 1;
    }
    
    function click(){
      if(document.all.aae145.value!='21'&&document.all.eae020.value!='25'){
        if(document.all.aae006.value==""||document.all.aae006.value==null){
            alert("该发放方式需要维护基本信息！");
              return ;   
           }
      }
        if(document.all.aka130.value==""){
        alert("报销类型不能为空");
          return false;   
      } 
      if(document.all.aae030.value==""){
        alert("开始时间不能为空");
          return false;   
      }
      if(document.all.aae031.value==""){
          alert("结束时间不能为空");
          return false;   
      }
      if(document.all.jbbm.value==""){
          alert("疾病不能为空");
          return false;   
      }
      if(document.all.ake013.value==""){
          alert("报销原因不能为空");
          return false;   
      }
      if(document.all.aaz107.value==""){
          alert("医疗机构不能为空");
          return false;   
      }
          
       var aka130=document.all.aka130.value;
       var aac001=document.all.aac001.value;  
       var aaz107=document.all.aaz107.value; 
       var eae020=document.all.eae020.value;
       var akc021=document.all.akc021.value;
       var date1 = document.all.aae030.value; 
    aae030=date1.replace(/(-)/g,"");
       var date2 = document.all.aae031.value;
       aae031=date2.replace(/(-)/g,"");
       var eke009=document.all.eke009.value;
    var qemDTO = {};
         qemDTO.aka130=aka130;
         qemDTO.aac001=aac001;
        qemDTO.eae020=eae020;
         qemDTO.akc021=akc021;
         qemDTO.aae030=aae030;
         qemDTO.aaz107=aaz107;
         qemDTO.aae031=aae031;   
         qemDTO.eke009=eke009;
      if(eke009.lastIndexOf(0)==',') {
     
      }else{
         qemDTO.eke009=qemDTO.eke009+',';
       }
      if(aac001!=""){ 
        checkMedReiReg1(qemDTO,checkMedReiReg1Success,null);
      }
  }
  
  function checkMedReiReg1Success(response){
    if(response.data.flag=='-1'){                 //住院期间不允许门诊；
      alert("此人就诊时间内处于在院状态");   //kc29  
    }
    if(response.data.flag2=='-1'||response.data.flag3=='-1'){//不允许重复住院
          alert("此人在该住院时间段内存在重复住院！");  
    }
    if(response.data.flag1=='1'){
      alert("该发票号中"+ response.data.eke009+"已在中心报销过！ 不允许重复报销");
          return;       
    }
    if(response.data.flag4=='1'){
      if(!confirm("本次住院存在个案稽查未通过记录！"+"\n"+"继续报销点 “确定”")){
            odin.reset();  
        }
    }// 该人员 该报销类型 该 就诊号  该医院 稽查驳回的
    if(MDParam.param1=='0'||MDParam.param1=='1'){
      if(response.data.flag5=='0'||(document.all.aae031.value.substr(0,4)<'2011'&&MDParam.param1=='1')){
        }
        else{
          if(yongduka=='0'){
                    /**
                     * 暂居外地和异地不需要读卡
                     */
            var params = {};
              params.querySQL = " select count(1) c from kc41_ydwxs where aac001='"+document.all.aac001.value+"'";
              params.sqlType = "SQL";
            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);         
            var data = odin.ext.decode(req.responseText).data.data;  
            if(data!=null&&data.length>0){
              selectData = new Array(data.length);
              if( data[0].c>0) {
              }else{
                 /**
                 * 主要取读卡记录 
                 */
                if(yongduka=='0')  {
                  var params = {};
                  params.querySQL = " select count(1) c from ywsl where aac001='"+document.all.aac001.value+"'"+
                    " and to_char(sysdate,'yyyymmdd')>=nvl(aae030,0) and to_char(sysdate,'yyyymmdd')<=nvl(aae031,0) and aae100='1' ";
                  params.sqlType = "SQL";
                  var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);         
                  var data = odin.ext.decode(req.responseText).data.data;  
                  selectData = new Array(data.length);
                  if(data!=null&&data.length>0){
                    if( data[0].c>0) {
                      
                    }else{
                      alert("请先读卡！");
                       return;
                    }
                  }
                }else{
                  alert("请先读卡！");
                    return;
                }              
            }
            }else{
               alert("请先读卡！");
               return;
            }
          }
      }
    }
      if(response.data.flag6=='-1'){
      alert("该人员不存在有效规定病登记");
      }
    var aae031=document.all.aae031.value;
      var date1 = aae031;
    var yy = date1.toString().substr(0,4);
    var mm= date1.toString().substr(5,2);
    var dd= date1.toString().substr(8,2);
    var sysdate=yy+mm+dd;
    document.all.akc021.value;
     document.all.jisuan.value='0';
         unchange="1";
    odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'',eke022:'',eke023:'',eke024:'',ake007:sysdate,eke057:'',eke056:1,akc268:'' ,aae013:'',eke009:'',费用分组:0});
  
}
var grid1Data_old;
function click1(){
  var store = Ext.getCmp('grid1').store;
  var grid1Data=new Array();
  grid1Data_old=new Array();
  var i=0;
  var k=0;  
  while(i<store.data.length){ 
    if(store.data.itemAt(i).get('check')==false||store.data.itemAt(i).get('check')==null){
        grid1Data[i]=new Ext.data.Record({});
        grid1Data[i].data.check=false;
        grid1Data[i].data.aka020=store.data.itemAt(i).get('aka020');
        grid1Data[i].data.gj=store.data.itemAt(i).get('gj');
        grid1Data[i].data.aka074=store.data.itemAt(i).get('aka074');
        grid1Data[i].data.aka052=store.data.itemAt(i).get('aka052');
        grid1Data[i].data.aka068=store.data.itemAt(i).get('aka068');
        grid1Data[i].data.akc226=store.data.itemAt(i).get('akc226');
        grid1Data[i].data.aae019=store.data.itemAt(i).get('aae019');
        grid1Data[i].data.djxe=store.data.itemAt(i).get('djxe');
        grid1Data[i].data.zfbl=store.data.itemAt(i).get('zfbl');
        grid1Data[i].data.zffy=store.data.itemAt(i).get('zffy');
        grid1Data[i].data.eke010=store.data.itemAt(i).get('eke010');
        grid1Data[i].data.aka070=store.data.itemAt(i).get('aka070');
        grid1Data[i].data.eke022=store.data.itemAt(i).get('eke022');
        grid1Data[i].data.akc268=store.data.itemAt(i).get('akc268');
        grid1Data[i].data.aaz231=store.data.itemAt(i).get('aaz231');
        grid1Data[i].data.aka063=store.data.itemAt(i).get('aka063');
        grid1Data[i].data.aka065=store.data.itemAt(i).get('aka065');
        grid1Data[i].data.ake003=store.data.itemAt(i).get('ake003');
        grid1Data[i].data.ake007=store.data.itemAt(i).get('ake007');
        grid1Data[i].data.ake001=store.data.itemAt(i).get('ake001');
        grid1Data[i].data.aae013=store.data.itemAt(i).get('aae013');
        grid1Data[i].data.eke057=store.data.itemAt(i).get('eke057');
        grid1Data[i].data.eke056=store.data.itemAt(i).get('eke056');
        grid1Data[i].data.eke009=store.data.itemAt(i).get('eke009');
        grid1Data[i].data.aka069=store.data.itemAt(i).get('aka069');
        grid1Data[i].data.费用分组=store.data.itemAt(i).get('费用分组');     
        i++;
      }
      else if(store.data.itemAt(i).get('check')!=null){
        grid1Data_old[k]=new Ext.data.Record({});
          grid1Data_old[k].data.check=true;
          grid1Data_old[k].data.aka020=store.data.itemAt(i).get('aka020');
          grid1Data_old[k].data.gj = store.data.itemAt(i).get('gj');
          grid1Data_old[k].data.aka074=store.data.itemAt(i).get('aka074');
          grid1Data_old[k].data.aka052=store.data.itemAt(i).get('aka052');
          grid1Data_old[k].data.aka068=store.data.itemAt(i).get('aka068');
          grid1Data_old[k].data.akc226=store.data.itemAt(i).get('akc226');
          grid1Data_old[k].data.aae019=store.data.itemAt(i).get('aae019');
          grid1Data_old[k].data.djxe=store.data.itemAt(i).get('djxe');
          grid1Data_old[k].data.zfbl=store.data.itemAt(i).get('zfbl');
          grid1Data_old[k].data.zffy=store.data.itemAt(i).get('zffy');
          grid1Data_old[k].data.eke010=store.data.itemAt(i).get('eke010');
          grid1Data_old[k].data.aka070=store.data.itemAt(i).get('aka070');
          grid1Data_old[k].data.eke022=store.data.itemAt(i).get('eke022');
          grid1Data_old[k].data.akc268=store.data.itemAt(i).get('akc268');
          grid1Data_old[k].data.aaz231=store.data.itemAt(i).get('aaz231');
          grid1Data_old[k].data.aka063=store.data.itemAt(i).get('aka063');
          grid1Data_old[k].data.aka065=store.data.itemAt(i).get('aka065');
          grid1Data_old[k].data.ake003=store.data.itemAt(i).get('ake003');
          grid1Data_old[k].data.ake007=store.data.itemAt(i).get('ake007');
          grid1Data_old[k].data.ake001=store.data.itemAt(i).get('ake001');
          grid1Data_old[k].data.aae013=store.data.itemAt(i).get('aae013');
          grid1Data_old[k].data.eke009=store.data.itemAt(i).get('eke009');
          grid1Data_old[k].data.aka069=store.data.itemAt(i).get('aka069');
          grid1Data_old[k].data.费用分组=store.data.itemAt(i).get('费用分组');     
            store.remove(store.data.itemAt(i));            
            k++;
      }            
    }   
    store.removeAll();
    store.add(grid1Data); 
  if(store.data.length==0){
      // 使能修改
    document.all('sakb020_combo').readOnly = false;  
    document.all('aka130_combo').readOnly = false;
     odin.setDateReadOnly("aae030",false);
     document.all.aae030.readOnly=false;
       odin.setDateReadOnly("aae031",false);
       document.all.aae031.readOnly=false; 
       document.all('saka120_combo').readOnly = false;
       document.all('ake013_combo').readOnly = false;
       document.all('ekz013_combo').readOnly = false;
       document.all.eke067.disabled=false ;
       document.all('aae145_combo').readOnly = false; 
      document.all.aae006.readOnly=false;
      document.all.ake008.readOnly=false;     
     document.all.eke009.readOnly=false;  
       unchange="0";   
        var aka130=document.all.aka130.value;
    if(aka130=='17'||aka130=='27'){
      document.all.eke067.disabled=false;//因公出差
    }else{
      document.all.eke067.disabled=true;//因公出差
    }
      return;
  }
}
function update1(){   
  if(document.all.baocun.value == 1 ){
    alert("不能重复结算");
    return;
  }   
  if(document.all.jisuan.value != 1 ){
    alert("请先进行试算");
    return;
  }
//  if(document.all.aae610.value == null || document.all.aae610.value == ""){
//    alert("获取受理单号出错");
//    return;
//  }
  var date1=SysParam.sysdate;
    odin.submit(document.ReiExpForm4,doSuccess1,null);  
}
function doSuccess1(response){
  alert("结算成功");
  document.all.baocun.value = 1;
  var date2=SysParam.sysdate;
  if(document.all.aka130.value=='12'||document.all.aka130.value=='13'||document.all.aka130.value=='17'||
     document.all.aka130.value=='18'||document.all.aka130.value=='19'){
    if(document.all.eae020.value=='27'){
    }
    else if(document.all.eae020.value=='25'){
      var params = {};
        params.querySQL = " select aka130,aaz216,aae283 from Kc25 a where a.aaz216=" + response.data.aaz216;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;   
      if(data!=null&&data.length>0){
        for (var i = 0; i < data.length; i++) {
          if(data[i].aka130=='15'){
            odin.billPrint("JX03010051","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }else {
            odin.billPrint("JX03010052","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }
        }
      }
//      odin.billPrint("JX03010052","","JSID "+response.data.aaz216+" JSCXH 1 ",true);
    }
    else{
      var params = {};
        params.querySQL = " select aka130,aaz216,aae283 from Kc25 a where a.aaz216=" + response.data.aaz216;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;   
      if(data!=null&&data.length>0){
        for (var i = 0; i < data.length; i++) {
          if(data[i].aka130=='15'){
            odin.billPrint("JX03010001","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }else {
            odin.billPrint("JX03010002","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }
        }
      }
//      odin.billPrint("JX03010002","","JSID "+response.data.aaz216+" JSCXH 1 ",true);
    }
  }
  else if(document.all.aka130.value=='21'||document.all.aka130.value=='23'||document.all.aka130.value=='26'||
      document.all.aka130.value=='27'||document.all.aka130.value=='28'){
    if(document.all.eae020.value=='27'){
      }
    else if(document.all.eae020.value=='25'){
      odin.billPrint("JX03010051","","JSID "+response.data.aaz216+" JSCXH 1 ",true);
    }
    else {
      odin.billPrint("JX03010001","","JSID "+response.data.aaz216+" JSCXH 1 ",true);
    }
  }
  else if(document.all.aka130.value=='15') {
    if(document.all.eae020.value=='25'){
      var params = {};
        params.querySQL = " select aka130,aaz216,aae283 from Kc25 a where a.aaz216=" + response.data.aaz216;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;   
      if(data!=null&&data.length>0){
        for (var i = 0; i < data.length; i++) {
          if(data[i].aka130=='12'){
            odin.billPrint("JX03010052","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }else {
            odin.billPrint("JX03010051","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }
        }
      }
    }
    else {
      var params = {};
        params.querySQL = " select aka130,aaz216,aae283 from Kc25 a where a.aaz216=" + response.data.aaz216;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;   
      if(data!=null&&data.length>0){
        for (var i = 0; i < data.length; i++) {
          if(data[i].aka130=='12'){
            odin.billPrint("JX03010002","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }else {
            odin.billPrint("JX03010001","","JSID "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
          }
        }
      }
    }
  }else if(document.all.aka130.value=='53' && document.all.eae020.value=='25') {
  	  //居民医保生育待遇零星报销拨付单 20200316
  	 odin.billPrint("JX03012020","","JSID "+response.data.aaz216+" JSCXH 1 ",true);
  }
  else{
    if(document.all.eae020.value=='25'){
      odin.billPrint("JX03010051","","JSID "+response.data.aaz216+" JSCXH 1 ",true);
    } else {
      odin.billPrint("JX03010001","","JSID "+response.data.aaz216+" JSCXH 1 ",true);
    }
  }
  if(document.all.eae020.value=='27'){
    odin.billPrint("JX03010004","","JSID "+response.data.aaz216,false);
  }
  else if(document.all.eae020.value=='29'&&document.all.aae031.value.toString().replace(/(-)/g,"")<'20110101'){
    odin.billPrint("JX03010013","","AAZ216 "+response.data.aaz216,true);
  }else{
    var params = {};
        params.querySQL = " select aka130,aaz216,aae283 from Kc25 a where a.aaz216=" + response.data.aaz216;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data;   
      if(data!=null&&data.length>0){
        for (var i = 0; i < data.length; i++) {
          odin.billPrint("JX03010008","","AAZ216 "+data[i].aaz216+" JSCXH "+data[i].aae283,true);
        }
      }
  }
    odin.reset(); 
}

//  function getEgressHospitalize(aaz267){
//    getKc20(aaz267,getKc20Success,null);
//  }
//  
//  function getKc20Success(response){
//    document.all.akb020.value = response.data.aaz294;
//    document.all.aaz107.value = response.data.aaz294;
//    odin.setSelectValue("sakb020", response.data.akc172);
//  }
//
//  function changeAaz267(){
//    getEgressHospitalize(document.all.aaz267.value);
//  }
function openMailAddressAdmin(){
  if(unchange=='1')  {
    return;
  }
  var type='';
  if(MDParam.param1=='25'){
    type='25';
  }
  var aac001=document.all.aac001.value;
  if(document.all.aae145.value!='51'&&document.all.aae145.value!='11'&&document.all.aae145.value!='12'){
    if(MDParam.param1=='25'){
      alert("只有财政零额转账支付才需要选择银行账号");
      return;
    }
    else{
      alert("只有转账支付或邮寄才需要选择相关信息");
      return;
    }
    return;
  }
  var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/mailaddressadmin/mailaddressadmin.jsp?aac001="+aac001+"&&type="+type,null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
  if(rs){
    if(rs.eac015){// 邮寄
      if(document.all.aae145.value=='12'){
        document.all.aae006.value=rs.eac015+"; "+rs.eac016+"; "+rs.eac014;
      }
    }
    if(rs.aae009){// 银行账号
      if(document.all.aae145.value=='11'){
        document.all.aae006.value=rs.aae009+"; "+rs.aae010;
      }
      else{
        document.all.aae006.value=rs.eaz049+"; "+rs.aae009+"; "+rs.aae010;
      }
      document.all.eke100.value=rs.eke100;
    }
  }
  else{
    document.all.eke100.value="";  
    document.all.aae006.value="";  
  }
}

function cl(){
//  alert(document.all.aae145.value);
  document.all.aae006.value="";
  document.all.eke100.value="";
  var aae145=document.all.aae145.value;
  if(aae145=='51'||aae145=='11'){
    var dto={};
      dto.aac001=document.all.aac001.value;
      dto.aae145="'11','51'";
    getAddress(dto,su,null);
  }
}
function su(response ){
  if(response.data.aae006!=null&&response.data.aae006!=""  ){
    document.all.aae006.value=response.data.aae006;
    document.all.eke100.value=response.data.eke100;
  }
  else{
    document.all.aae006.value="";
  }
}
function showResultText(btn){
  alert(value);   
}

function getylzh(){
  var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/reimburseexpense/getylzh.jsp",null,"help:no;status:no;dialogWidth:15;dialogHeight:7");
  if(rs){
    var params = {};
        params.querySQL = " select aac001 from acac where aaaa01='5' and eacc01='"+ rs.ylzh.toUpperCase()    +"'";
        params.sqlType = "SQL";
      var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
      var data = odin.ext.decode(req.responseText).data.data;   
    var aac001="";
    if(data!=null&&data.length>0){
      selectData = new Array(data.length);
      aac001=  data[0].aac001;   
    }else{
      odin.reset();
    }
      if(aac001!="null"&&aac001!=""){
      odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
                       {'personId':aac001},
                       intelligentSearch_setPersonDetails,
                       null);
       }
  }
  return;
}
/**
 * 登记调查信息
 */
function inquiry(){
  var obj ={};
    obj.aac001=document.all.aac001.value;
    obj.ekc001=document.all.ekc001.value;
    obj.eaz032=null;
  var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/inquiryexpense/InquiryExpense.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");  
  if(rs){
    qingKong();
  }
}
//获取太保自费信息
var type;
function getTBData(){
  type='1';
  getdata();
}
//获取医院上传自费信息
function getYYData(){
  type='2';
  getdata();
}
function getdata(){
  var aka130=document.all.aka130.value;
  if(aka130==""||aka130==null){
    alert("请选择报销类型");
    return false;
  }
  var aae030=document.all.aae030.value.toString().replace(/(-)/g,"");
  if(aae030==""||aae030==null){
    alert("请选择开始时间");
    return false;
  }
  var aae031=document.all.aae031.value.toString().replace(/(-)/g,"");
  if(aae031==""||aae031==null){
    alert("请选择结束时间");
    return false;
  }
  var jbbm=document.all.jbbm.value;
  if(jbbm==""||jbbm==null){
    alert("请选择疾病");
    return false;
  }
  var aaz107=document.all.aaz107.value;
  if(aaz107==""||aaz107==null){
    alert("请选择医院");
    return false;
  }
  var akc190=document.all.akc190.value;
  if(akc190==""||akc190==null){
    alert("请输入<流水号>");
    return false;
  }
  var ekc001=document.all.ekc001.value;
  if(ekc001==null||ekc001==''){
    ekc001='0';
  }
  var dto={};
    dto.aac001=document.all.aac001.value;
    //dto.aae135=document.all.aae135.value;
    dto.aac003=document.all.aac003.value;
    dto.ekc001=ekc001;
    dto.aae030=aae030;
    dto.aae031=aae031;
    dto.aaz107=aaz107;
    dto.akc190=akc190;
    dto.jbbm=jbbm;
    dto.type=type;
  getSelfPay(dto,getPaySuccess,getFail);
}
function getFail(response){
  alert(response.mainMessage);
  var grid1Store=Ext.getCmp("grid1").store;
  grid1Store.removeAll();
}
function getPaySuccess(response){
  var grid1Store=Ext.getCmp("grid1").store;
  var grid1Data=new Array(response.data.list.length);
  for(var i=0;i<response.data.list.length;i++){
    grid1Data[i]=new Ext.data.Record({});
    grid1Data[i].data.aka020=response.data.list[i].ake006; //社保目录名称 
    grid1Data[i].data.gj = response.data.list[i].gj;
    grid1Data[i].data.ake001=response.data.list[i].ake001; //社保目录编码
    grid1Data[i].data.aka063=response.data.list[i].aka063;//药品收费类别
    grid1Data[i].data.aka074=response.data.list[i].aka074; //规格
    grid1Data[i].data.aka070=response.data.list[i].aka070; //剂型
    grid1Data[i].data.aka052=response.data.list[i].aka067; //单位
    grid1Data[i].data.aka068=response.data.list[i].aka068; //单价
    grid1Data[i].data.akc226=response.data.list[i].akc226;  //数量
    grid1Data[i].data.eke056=response.data.list[i].eke056;  //贴数
    grid1Data[i].data.aae019=response.data.list[i].aae019;  //金额
    grid1Data[i].data.eke022=response.data.list[i].eke022; //合计自负费用
    
    grid1Data[i].data.zfbl=response.data.list[i].aka069;     //自负比例
    grid1Data[i].data.zffy=response.data.list[i].akc228;     //自负金额
    
      grid1Data[i].data.aaz231=response.data.list[i].aaz231;//社保目录ID
    grid1Data[i].data.aka065=response.data.list[i].aka065;//收费项目等级
    grid1Data[i].data.ake003=response.data.list[i].ake003;
    grid1Data[i].data.eke010=response.data.list[i].eke010; //限制标志
        grid1Data[i].data.djxe=response.data.list[i].djxe;      //单价限额
    grid1Data[i].data.ake007=response.data.list[i].ake007;//费用发生日期
    grid1Data[i].data.eke057=response.data.list[i].eke057;
    grid1Data[i].data.akc228=response.data.list[i].akc228; //自付金额
    grid1Data[i].data.akc268=response.data.list[i].akc268; //超限价自付金额
    //嘉兴新加
    grid1Data[i].data.aae013=response.data.list[i].aae013; //备注
    grid1Data[i].data.费用分组=0;
  }      
  grid1Store.removeAll();
  grid1Store.add(grid1Data);
}

function gj(value, params, record,rowIndex,colIndex,ds){
  
  var fla='高级';
  //opseno='K1007500002368';
  
  //var opseno = record.data.openiman;
  var akc021 = document.all.akc021.value;
  document.all.rowId.value=rowIndex;

  return "<a href='javascript:query("+akc021+")'>"+fla+"</a>";
  //var rs=window.showModalDialog(contextPath+"/pages/common/ProjectNameQuery.jsp?",window,"status:no;scroll:yes;dialogWidth:680px;dialogHeight:630px");
     //document.all.rowIndex.value=rowIndex;
     //document.all.colIndex.value=colIndex;
//     if(value!=""&&value!=null){
//        if(value.indexOf("|")>-1){
//            var arrUrl = value.split("|");
//            var strUrl ="";
//            for(var i = 0; i < arrUrl.length; i++){
//                 
//                 if(arrUrl[i].indexOf(":")>-1){
//                      var arrEvent = arrUrl[i].split(":");       
//                      if(i==0){                       
//                         strUrl ="<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
//                      }else{
//                         strUrl = strUrl +"/"+ "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
//                      }   
//                 }
//            }
//            //alert(strUrl);
//            return strUrl;
//        }else{
//           if(value.indexOf(":")>-1){
//              var arrEvent = value.split(":");    
//              return "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
//           }
//        }
//     }   
}

function query(akc021){
  
  var rs=window.showModalDialog(contextPath+"/pages/common/ProjectNameQuery.jsp?akc021="+akc021+"",window,"status:no;scroll:yes;dialogWidth:720px;dialogHeight:530px");
  if(rs.ake001!=null){
    var ake001 = rs.ake001;
    var ake002 = rs.ake002;
    var ake003 = rs.ake003;
    getMedicineById2(ake001,ake002,ake003);
  }
}
  
function geteke009(record,index){
//          var aae146=document.all.aae146.value;
//          if(aae146!=null&&aae146!=""){
//          var sql=" select aaz308 from bx_19002 where  aae146='"+aae146+"'";
//          var params = {};
//            params.querySQL = sql;
//            params.sqlType = "SQL";
//            var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
//            var data = odin.ext.decode(req.responseText).data.data; 
//        	if(data!=null&&data.length>0){
//            	document.all.aaz308_bx19002.value=data[0].aaz308;		 
//    		}else{
//    			alert("该快递单号未查询到快递信息");
//    			document.all.aae146.value="";
//    		} 
//         }
alert(record.data.ake002);
}

