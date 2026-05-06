
//var host = "http://192.168.12.119:17091";
var host = "http://10.80.77.135:17091";

// 补打通用方法
function reportAgain(waterMarkName,reportName,printMap){
  waterMarkName = encodeURI(encodeURI(waterMarkName));
  var url = host + "/httpService/printReport.pdf?reportName="+reportName+"&waterMarkName="+waterMarkName+"&printMap=";
  printMap = encodeURI(encodeURI(printMap));
  url += printMap;
  window.open(url);
}


function report6(waterMarkName, //水印内容，必须要
          reportName,//报表名称，即放软报表的cpt的文件名
          aac147,//身份证
          report_no,//单据号
          aac003,//姓名
          aac004,//性别
          aae006,//地址
          aaf013,//镇
          aaf030,//社区
          aac067,//电话
          bab110,//征地时间
          bac032,//县市区
          aaz289,//征地档次
          payyear,//每年缴费金额
          yearnum,//补缴年限
          paylow,//小写金额
          payup  //大写金额
          ){
  waterMarkName = encodeURI(encodeURI(waterMarkName));
  var url = host + "/httpService/printReport.pdf?reportName="+reportName+"&waterMarkName="+waterMarkName+"&printMap=";
  var printMap = encodeURI(encodeURI("\"AAC147\":\""+aac147+"\"," +
      "\"REPORT_NO\":\""+report_no+"\"," +
      "\"AAC003\":\""+aac003+"\"," +
      "\"AAC004\":\""+aac004+"\"," +
      "\"AAE006\":\""+aae006+"\"," +
      "\"AAF013\":\""+aaf013+"\"," +
      "\"AAF030\":\""+aaf030+"\"," +
      "\"AAC067\":\""+aac067+"\"," +
      "\"BAB110\":\""+bab110+"\"," +
      "\"bac032\":\""+bac032+"\"," +
      "\"AAZ289\":\""+aaz289+"\"," +
      "\"YEARPAY\":\""+payyear+"\"," +
      "\"YEARNUM\":\""+yearnum+"\"," +
      "\"PAYLOW\":\""+paylow+"\"," +
      "\"PAYUP\":\""+payup+"\""));
  url += printMap;
  window.open(url);
}

function report7(waterMarkName, //水印内容，必须要
    reportName,//报表名称，即放软报表的cpt的文件名
          aac147,//身份证
          report_no,//单据号
          aac003,//姓名
          aac004,//性别
          aae006,//地址
          aaf013,//镇
          aaf030,//社区
          aac067,//电话
          bab110,//征地时间
          bac032,//县市区
          eae007a,//领取生活补贴起始时间
          eae007b,// 领取居保待遇起始时间
          aae010kh,//社保卡号
          aae008,//开户银行
          aae010,//银行账号
          aae013 //备注 
          ){
  waterMarkName = encodeURI(encodeURI(waterMarkName));
  var url = host + "/httpService/printReport.pdf?reportName="+reportName+"&waterMarkName="+waterMarkName+"&printMap=";
  var printMap = encodeURI(encodeURI("\"AAC147\":\""+aac147+"\"," +
      "\"REPORT_NO\":\""+report_no+"\"," +
      "\"AAC003\":\""+aac003+"\"," +
      "\"AAC004\":\""+aac004+"\"," +
      "\"AAE006\":\""+aae006+"\"," +
      "\"AAF013\":\""+aaf013+"\"," +
      "\"AAF030\":\""+aaf030+"\"," +
      "\"AAC067\":\""+aac067+"\"," +
      "\"BAB110\":\""+bab110+"\"," +
      "\"bac032\":\""+bac032+"\"," +
      "\"EAE007A\":\""+eae007a+"\"," +
      "\"EAE007B\":\""+eae007b+"\"," +
      "\"AAE010kh\":\""+aae010kh+"\"," +
      "\"AAE008\":\""+aae008+"\"," +
      "\"AAE010\":\""+aae010+"\"," +
      "\"AAE013\":\""+aae013+"\""));
  url += printMap;
  window.open(url);
}



